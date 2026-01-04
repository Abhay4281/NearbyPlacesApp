import React, { useEffect, useState } from 'react';
import {
  StatusBar,
  StyleSheet,
  useColorScheme,
  View,
  PermissionsAndroid,
  Platform,
  Text,
} from 'react-native';
import MapView, { Marker } from 'react-native-maps';
import { SafeAreaProvider, useSafeAreaInsets } from 'react-native-safe-area-context';
import { NativeModules } from 'react-native';

interface Place {
  id: string;
  name: string;
  latitude: number;
  longitude: number;
  distance: number;
}

export default function App() {
  const isDarkMode = useColorScheme() === 'dark';

  return (
    <SafeAreaProvider>
      <StatusBar barStyle={isDarkMode ? 'light-content' : 'dark-content'} />
      <AppContent />
    </SafeAreaProvider>
  );
}

function AppContent() {
  const safeAreaInsets = useSafeAreaInsets();
  const [places, setPlaces] = useState<Place[]>([]);
  const [permissionGranted, setPermissionGranted] = useState(false);

  // Request location permission on mount
  useEffect(() => {
    const requestPermission = async () => {
      if (Platform.OS === 'android') {
        try {
          const granted = await PermissionsAndroid.request(
            PermissionsAndroid.PERMISSIONS.ACCESS_FINE_LOCATION
          );
          setPermissionGranted(granted === PermissionsAndroid.RESULTS.GRANTED);
        } catch (err) {
          console.warn(err);
          setPermissionGranted(false);
        }
      } else {
        setPermissionGranted(true);
      }
    };
    requestPermission();
  }, []);

  // Fetch nearby places when permission is granted
  useEffect(() => {
    if (!permissionGranted) return;

    (async () => {
      try {
        const result: Place[] = await NativeModules.PlacesModule.fetchNearbyPlaces();
        setPlaces(result);
      } catch (err) {
        console.error('Error fetching places:', err);
      }
    })();
  }, [permissionGranted]); // No missing dependency warning now

  if (!permissionGranted) {
    return <Text style={{ margin: 20 }}>Location permission denied</Text>;
  }

  return (
    <View style={[styles.container, { paddingTop: safeAreaInsets.top }]}>
      <MapView
        style={styles.map}
        initialRegion={{
          latitude: 28.6139, // Default to Delhi
          longitude: 77.209,
          latitudeDelta: 0.01,
          longitudeDelta: 0.01,
        }}
      >
        {places.map(place => (
          <Marker
            key={place.id}
            coordinate={{ latitude: place.latitude, longitude: place.longitude }}
            title={place.name}
            description={`Distance: ${place.distance} km`}
          />
        ))}
      </MapView>
    </View>
  );
}


const styles = StyleSheet.create({
  container: {
    flex: 1,
  },
  map: {
    flex: 1,
  },
});
