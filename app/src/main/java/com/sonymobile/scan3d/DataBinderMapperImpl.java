package com.sonymobile.scan3d;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;

import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

import com.sonymobile.scan3d.databinding.ComponentFaceblendBottomBarBindingImpl;
import com.sonymobile.scan3d.databinding.ComponentFaceblendBottomBarBindingLandImpl;
import com.sonymobile.scan3d.databinding.ComponentFaceblendSeekbarBindingImpl;
import com.sonymobile.scan3d.databinding.ComponentSharingBarBindingImpl;
import com.sonymobile.scan3d.databinding.ComponentSharingBarItemBindingImpl;
import com.sonymobile.scan3d.databinding.PrintPreviewBarBindingImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/** 依原廠 apk 重建：資料繫結編譯器產生的版面對應表，原始碼反編譯時遺漏。 */
public class DataBinderMapperImpl extends DataBinderMapper {
    private static final int LAYOUT_COMPONENTFACEBLENDBOTTOMBAR = 1;
    private static final int LAYOUT_COMPONENTFACEBLENDSEEKBAR = 2;
    private static final int LAYOUT_COMPONENTSHARINGBAR = 3;
    private static final int LAYOUT_COMPONENTSHARINGBARITEM = 4;
    private static final int LAYOUT_PRINTPREVIEWBAR = 5;

    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(5);

    static {
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.component_faceblend_bottom_bar, LAYOUT_COMPONENTFACEBLENDBOTTOMBAR);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.component_faceblend_seekbar, LAYOUT_COMPONENTFACEBLENDSEEKBAR);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.component_sharing_bar, LAYOUT_COMPONENTSHARINGBAR);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.component_sharing_bar_item, LAYOUT_COMPONENTSHARINGBARITEM);
        INTERNAL_LAYOUT_ID_LOOKUP.put(R.layout.print_preview_bar, LAYOUT_PRINTPREVIEWBAR);
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent component, View view, int layoutId) {
        int localizedLayoutId = INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId);
        if (localizedLayoutId <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (localizedLayoutId) {
            case LAYOUT_COMPONENTFACEBLENDBOTTOMBAR:
                if ("layout/component_faceblend_bottom_bar_0".equals(tag)) {
                    return new ComponentFaceblendBottomBarBindingImpl(component, view);
                }
                if ("layout-land/component_faceblend_bottom_bar_0".equals(tag)) {
                    return new ComponentFaceblendBottomBarBindingLandImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for component_faceblend_bottom_bar is invalid. Received: " + tag);
            case LAYOUT_COMPONENTFACEBLENDSEEKBAR:
                if ("layout/component_faceblend_seekbar_0".equals(tag)) {
                    return new ComponentFaceblendSeekbarBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for component_faceblend_seekbar is invalid. Received: " + tag);
            case LAYOUT_COMPONENTSHARINGBAR:
                if ("layout/component_sharing_bar_0".equals(tag)) {
                    return new ComponentSharingBarBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for component_sharing_bar is invalid. Received: " + tag);
            case LAYOUT_COMPONENTSHARINGBARITEM:
                if ("layout/component_sharing_bar_item_0".equals(tag)) {
                    return new ComponentSharingBarItemBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for component_sharing_bar_item is invalid. Received: " + tag);
            case LAYOUT_PRINTPREVIEWBAR:
                if ("layout/print_preview_bar_0".equals(tag)) {
                    return new PrintPreviewBarBindingImpl(component, view);
                }
                throw new IllegalArgumentException("The tag for print_preview_bar is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override
    public ViewDataBinding getDataBinder(DataBindingComponent component, View[] views, int layoutId) {
        if (views == null || views.length == 0) {
            return null;
        }
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(layoutId) > 0 && views[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override
    public int getLayoutId(String tag) {
        if (tag == null) {
            return 0;
        }
        Integer id = InnerLayoutIdLookup.sKeys.get(tag);
        return id == null ? 0 : id;
    }

    @Override
    public String convertBrIdToString(int localId) {
        return InnerBrLookup.sKeys.get(localId);
    }

    @Override
    public List<DataBinderMapper> collectDependencies() {
        ArrayList<DataBinderMapper> result = new ArrayList<>(1);
        result.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return result;
    }

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys = new SparseArray<>(7);

        static {
            sKeys.put(BR._all, "_all");
            sKeys.put(BR.improveDrawable, "improveDrawable");
            sKeys.put(BR.drawable, "drawable");
            sKeys.put(BR.socleDrawable, "socleDrawable");
            sKeys.put(BR.animText, "animText");
            sKeys.put(BR.text, "text");
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys = new HashMap<>(6);

        static {
            sKeys.put("layout/component_faceblend_bottom_bar_0", R.layout.component_faceblend_bottom_bar);
            sKeys.put("layout-land/component_faceblend_bottom_bar_0", R.layout.component_faceblend_bottom_bar);
            sKeys.put("layout/component_faceblend_seekbar_0", R.layout.component_faceblend_seekbar);
            sKeys.put("layout/component_sharing_bar_0", R.layout.component_sharing_bar);
            sKeys.put("layout/component_sharing_bar_item_0", R.layout.component_sharing_bar_item);
            sKeys.put("layout/print_preview_bar_0", R.layout.print_preview_bar);
        }
    }
}
