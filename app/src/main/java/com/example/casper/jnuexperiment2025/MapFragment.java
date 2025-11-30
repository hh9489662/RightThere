package com.example.casper.jnuexperiment2025;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.tencent.tencentmap.mapsdk.maps.CameraUpdate;
import com.tencent.tencentmap.mapsdk.maps.CameraUpdateFactory;
import com.tencent.tencentmap.mapsdk.maps.TencentMap;
import com.tencent.tencentmap.mapsdk.maps.TextureMapView;
import com.tencent.tencentmap.mapsdk.maps.model.BitmapDescriptorFactory;
import com.tencent.tencentmap.mapsdk.maps.model.CameraPosition;
import com.tencent.tencentmap.mapsdk.maps.model.LatLng;
import com.tencent.tencentmap.mapsdk.maps.model.Marker;
import com.tencent.tencentmap.mapsdk.maps.model.MarkerOptions;

public class MapFragment extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private String mParam1;
    private String mParam2;

    // 全局保存TextureMapView，避免重复创建（核心抗黑屏）
    private TextureMapView mapView;
    private TencentMap tencentMap;
    private boolean isInited = false; // 只初始化一次

    public MapFragment() {}

    public static MapFragment newInstance(String param1, String param2) {
        MapFragment fragment = new MapFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.fragment_map, container, false);
        // 绑定布局中的TextureMapView（ID和布局一致）
        mapView = rootView.findViewById(R.id.map_view_content);

        // 只初始化一次，避免重复添加标记
        if (!isInited) {
            initMap();
            isInited = true;
        }
        return rootView;
    }

    // 地图核心初始化（定位+标记）
    private void initMap() {
        if (mapView == null) return;

        tencentMap = mapView.getMap();
        tencentMap.getUiSettings().setZoomGesturesEnabled(true); // 允许手指缩放

        // 暨南大学珠海校区精准坐标
        LatLng centerPoint = new LatLng(22.255453, 113.54145);
        // 定位到校区（缩放17级，清晰显示区域）
        CameraUpdate cameraUpdate = CameraUpdateFactory.newCameraPosition(
                new CameraPosition(centerPoint, 17, 0, 0)
        );
        tencentMap.moveCamera(cameraUpdate);

        // 处理标记图标（避免图片缺失崩溃）
        Bitmap originalBitmap = BitmapFactory.decodeResource(getResources(), R.drawable.funny_2);
        if (originalBitmap != null) {
            // 缩放图标（100x100，避免过大）
            Bitmap scaledBitmap = Bitmap.createScaledBitmap(originalBitmap, 100, 100, true);
            Marker marker = tencentMap.addMarker(new MarkerOptions(centerPoint)
                    .icon(BitmapDescriptorFactory.fromBitmap(scaledBitmap))
                    .title("jnu Zhuhai"));
            marker.setClickable(true);
            originalBitmap.recycle(); // 回收内存
        } else {
            // 没有funny_2图片时，用默认红色标记
            Marker marker = tencentMap.addMarker(new MarkerOptions(centerPoint)
                    .icon(BitmapDescriptorFactory.defaultMarker())
                    .title("jnu Zhuhai"));
            marker.setClickable(true);
        }

        // 添加校区文字标记
        LatLng textPosition = new LatLng(centerPoint.latitude - 0.0005, centerPoint.longitude);
        tencentMap.addMarker(new MarkerOptions(textPosition)
                .title("暨南大学珠海校区"));

        // 标记点击弹窗
        tencentMap.setOnMarkerClickListener(marker -> {
            Toast.makeText(getActivity(), marker.getTitle(), Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    // 补全生命周期，避免内存泄漏+稳定显示
    @Override
    public void onResume() {
        super.onResume();
        if (mapView != null) mapView.onResume();
    }

    @Override
    public void onPause() {
        super.onPause();
        if (mapView != null) mapView.onPause();
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (mapView != null) mapView.onDestroy();
    }
}