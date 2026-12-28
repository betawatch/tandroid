// default package

import android.util.Log;

/* loaded from: classes.dex */
public final class y9g extends p8g {
    public final /* synthetic */ byte i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y9g(y7g y7gVar, String str, Object obj, byte b) {
        super(y7gVar, str, obj);
        this.i = b;
    }

    @Override // p8g
    public final /* synthetic */ Object d(String str) {
        switch (this.i) {
            case 0:
                if (qji.c.matcher(str).matches()) {
                    return Boolean.TRUE;
                }
                if (qji.d.matcher(str).matches()) {
                    return Boolean.FALSE;
                }
                String str2 = this.b;
                StringBuilder sb = new StringBuilder(str.length() + str2.length() + 28);
                sb.append("Invalid boolean value for ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str);
                Log.e("PhenotypeFlag", sb.toString());
                return null;
            default:
                return str;
        }
    }
}
