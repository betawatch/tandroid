// default package

import android.text.TextUtils;
import org.telegram.tgnet.SerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xda {
    public zy8 a;
    public long b;
    public boolean c;
    public boolean d;
    public long e;

    public xda(zy8 zy8Var) {
        this.a = zy8Var;
    }

    public static xda a(int i, SerializedData serializedData) {
        long j;
        long j2;
        u76 a = zy8.a();
        String readString = serializedData.readString(false);
        if (readString == null) {
            readString = "";
        }
        a.c = readString;
        a.b = serializedData.readInt32(false);
        String readString2 = serializedData.readString(false);
        if (readString2 == null) {
            readString2 = "";
        }
        a.d = readString2;
        String readString3 = serializedData.readString(false);
        if (readString3 == null) {
            readString3 = "";
        }
        a.e = readString3;
        String readString4 = serializedData.readString(false);
        a.f = readString4 != null ? readString4 : "";
        if (i >= 2) {
            j = serializedData.readInt64(false);
            j2 = serializedData.readInt64(false);
        } else {
            j = 0;
            j2 = 0;
        }
        if (i >= 3) {
            a.p(zy8.f(serializedData.readInt32(false)));
        } else {
            a.p(TextUtils.isEmpty(readString4) ? 1 : 2);
        }
        xda xdaVar = new xda(a.d());
        xdaVar.e = j2;
        xdaVar.b = j;
        xdaVar.d = j > 0;
        return xdaVar;
    }
}
