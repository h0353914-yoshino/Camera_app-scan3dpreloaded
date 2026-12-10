package androidx.databinding;

/** 依原廠 apk 重建：資料繫結編譯器產生的總對應表，原始碼反編譯時遺漏。 */
public class DataBinderMapperImpl extends MergedDataBinderMapper {
    DataBinderMapperImpl() {
        addMapper(new com.sonymobile.scan3d.DataBinderMapperImpl());
    }
}
