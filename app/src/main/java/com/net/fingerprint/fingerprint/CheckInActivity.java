package com.net.fingerprint.fingerprint;


import android.location.Location;
import android.os.Build;
import android.os.Bundle;

import android.support.annotation.NonNull;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.widget.Toast;

import com.mapbox.android.core.permissions.PermissionsListener;
import com.mapbox.android.core.permissions.PermissionsManager;
import com.mapbox.geojson.Point;
import com.mapbox.mapboxsdk.Mapbox;
import com.mapbox.mapboxsdk.annotations.Marker;
import com.mapbox.mapboxsdk.constants.Style;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.location.LocationComponent;
import com.mapbox.mapboxsdk.location.modes.CameraMode;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.OnMapReadyCallback;

import java.util.List;


public class CheckInActivity extends AppCompatActivity implements PermissionsListener, OnMapReadyCallback {

    MapboxMap mapboxMap = null;

    private MapView mapView;
    // variables for adding a marker
    private Location originLocation;
    private LatLng originCoord;

    //R.style.NavigationMapRoute
    private Marker destinationMarker;
    private PermissionsManager permissionsManager;
        @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
            Mapbox.getInstance(this, getString(R.string.access_token));

            setContentView(R.layout.activity_check_in);

           /* if(Build.VERSION.SDK_INT < 23){
// your code here
            }else {
                requestContactPermission();
            }*/
        mapView = (MapView) findViewById(R.id.mapView2);
        mapView.onCreate(savedInstanceState);
        mapView.setStyleUrl(Style.SATELLITE);
        mapView.setCameraDistance(12);
        mapView.getMapAsync(this);
      //  Mapbox.getInstance(this, getString(R.string.access_token));

      //  if (savedInstanceState == null) {

            // Create fragment
           // transaction = getFragmentManager().beginTransaction();

           // LatLng patagonia = new LatLng(-52.6885, -70.1395);

            // Build mapboxMap
         /*  MapboxMapOptions options = new MapboxMapOptions();
      options.styleUrl(Style.SATELLITE);
          options.camera(new CameraPosition.Builder()
                 .target(patagonia)
              .zoom(1)
            .build());*/
           //
            // Create map fragment
            //mapFragment = MapFragment.newInstance(options);

            // Add map fragment to parent container
            //transaction.add(R.id.content_frame, mapFragment, "com.mapbox.map");
           // transaction.commit();
       // } else {
      //      mapFragment = (MapFragment) getFragmentManager().findFragmentByTag("com.mapbox.map");
     //   }

   // mapFragment.getMapAsync(this);
    }
        @Override
        protected void onStart() {
            super.onStart();
            mapView.onStart();

        }

        @Override
        protected void onResume() {
            super.onResume();
            mapView.onResume();

        }

        @Override
        protected void onPause() {
            super.onPause();
            mapView.onPause();
        }

        @Override
        protected void onStop() {
            super.onStop();
            mapView.onStop();
        }

        @Override
        protected void onSaveInstanceState(Bundle outState) {
            super.onSaveInstanceState(outState);
            mapView.onSaveInstanceState(outState);

        }

        @Override
        protected void onDestroy() {

            super.onDestroy();


            //if (Thread.currentThread().isAlive())
            //  Thread.currentThread().destroy();
            mapView.onDestroy();

        }

        @Override
        public void onLowMemory() {
            super.onLowMemory();
            mapView.onLowMemory();
        }


        @SuppressWarnings({"MissingPermission"})

        private void enableLocationComponent() {
            //Check if permissions are enabled and if not request
            try {
                if (PermissionsManager.areLocationPermissionsGranted(this)) {
                    // Activate the MapboxMap LocationComponent to show user location
                    // Adding in LocationComponentOptions is also an optional parameter
                    LocationComponent locationComponent = mapboxMap.getLocationComponent();
                    locationComponent.activateLocationComponent(this);
                    locationComponent.setLocationComponentEnabled(true);
                    // Set the component's camera mode
                    locationComponent.setCameraMode(CameraMode.TRACKING);

                    originLocation = locationComponent.getLastKnownLocation();


                    originCoord = new LatLng(originLocation.getLatitude(), originLocation.getLongitude());

                } else {
                    permissionsManager = new PermissionsManager(this);
                    permissionsManager.requestLocationPermissions(this);
                }
            } catch (Exception e) {
                Log.d("TAG", "enableLocationComponent: faild please check d");
            }
        }

        @Override
        public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
            permissionsManager.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }

        @Override
        public void onExplanationNeeded(List<String> permissionsToExplain) {
            Toast.makeText(this, R.string.user_location_permission_explanation, Toast.LENGTH_LONG).show();
        }

        @Override
        public void onPermissionResult(boolean granted) {
            if (granted) {
                enableLocationComponent();
            } else {
                Toast.makeText(this, R.string.user_location_permission_not_granted, Toast.LENGTH_LONG).show();
                finish();
            }
        }

    @Override
    public void onMapReady(MapboxMap mapboxMa) {
        try {
            mapboxMap = mapboxMa;
            if (mapboxMa != null) {
                mapboxMap.setMinZoomPreference(14);
            }

            enableLocationComponent();
            // enableLocationComponent();
            //  originCoord = new LatLng(originLocation.getLatitude(), originLocation.getLongitude());

            // enableLocationComponent();
        } catch (Exception ex) {

        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}





