// default package

import android.location.Address;
import android.location.Geocoder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ double c;
    public final /* synthetic */ double d;

    public /* synthetic */ xra(FrameLayout frameLayout, double d, double d2, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = d;
        this.d = d2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                yra yraVar = (yra) this.b;
                double d = this.c;
                double d2 = this.d;
                try {
                    List<Address> fromLocation = new Geocoder(a.b, jh6.D0().y).getFromLocation(d, d2, 1);
                    if (fromLocation.isEmpty()) {
                        String c = dj6.c(d2, d);
                        yraVar.L = c;
                        if (c == null) {
                            yraVar.L = "";
                        } else {
                            yraVar.L = "🌊 " + ((Object) yraVar.L);
                        }
                    } else {
                        Address address = fromLocation.get(0);
                        StringBuilder sb = new StringBuilder();
                        HashSet hashSet = new HashSet();
                        hashSet.add(address.getSubAdminArea());
                        hashSet.add(address.getAdminArea());
                        hashSet.add(address.getLocality());
                        hashSet.add(address.getCountryName());
                        Iterator it = hashSet.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (!TextUtils.isEmpty(str)) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append(str);
                            }
                        }
                        yraVar.L = sb.toString();
                        String b = dj6.b(address.getCountryCode());
                        if (b != null && ay3.g(b) != null) {
                            yraVar.L = b + " " + ((Object) yraVar.L);
                        }
                    }
                } catch (Exception unused) {
                }
                am.f3(new xra(yraVar, d, d2, (byte) 1));
                break;
            case 1:
                yra yraVar2 = (yra) this.b;
                double d3 = this.c;
                double d4 = this.d;
                yraVar2.I = d3;
                yraVar2.J = d4;
                yraVar2.H = false;
                CharSequence charSequence = yraVar2.L;
                kua kuaVar = yraVar2.d;
                CharSequence m = ay3.m(charSequence, kuaVar.getPaint().getFontMetricsInt(), false, null, 0);
                yraVar2.L = m;
                kuaVar.l(m, false);
                break;
            default:
                ((i62) this.b).v0(this.c, this.d);
                break;
        }
    }
}
