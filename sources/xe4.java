// default package

import java.io.File;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xe4 extends d26 implements tt4 {
    public static final xe4 c;
    public static final xe4 d;
    public static final xe4 e;
    public final /* synthetic */ byte b;

    static {
        int i = 1;
        c = new xe4(i, (byte) 0);
        d = new xe4(i, (byte) 1);
        e = new xe4(i, (byte) 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xe4(int i, byte b) {
        super(i);
        this.b = b;
    }

    @Override // tt4
    public final Object invoke(Object obj) {
        String valueOf;
        int i;
        switch (this.b) {
            case 0:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new jra(absolutePath);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                if (value instanceof byte[]) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "[");
                    int i2 = 0;
                    for (byte b : (byte[]) value) {
                        i2++;
                        if (i2 > 1) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) String.valueOf((int) b));
                    }
                    sb.append((CharSequence) "]");
                    valueOf = sb.toString();
                } else {
                    valueOf = String.valueOf(entry.getValue());
                }
                return sw6.p(((po8) entry.getKey()).a, " = ", valueOf, new StringBuilder("  "));
            default:
                ArrayList arrayList = ((oad) obj).a;
                ArrayList arrayList2 = new ArrayList(xm2.c(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    kad kadVar = (kad) obj2;
                    int i4 = kadVar.c;
                    if (i4 == 0) {
                        i = 0;
                    } else if (i4 != 1) {
                        i = 2;
                        if (i4 != 2) {
                            i = 3;
                            if (i4 != 3) {
                                i = 4;
                                if (i4 != 4) {
                                    s5d.g(kadVar.c, "Unknown capability status: ");
                                    return null;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        i = 1;
                    }
                    arrayList2.add(new zic(kadVar.a, i, kadVar.b));
                }
                return arrayList2;
        }
    }
}
