// default package

import android.net.Uri;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu implements mbf {
    public final /* synthetic */ l a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean[] c;
    public final /* synthetic */ ev d;

    public /* synthetic */ zu(l lVar, String str, boolean[] zArr, ev evVar) {
        this.a = lVar;
        this.b = str;
        this.c = zArr;
        this.d = evVar;
    }

    @Override // mbf
    public final Object run() {
        String str = this.b;
        if (!f21.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        l lVar = this.a;
        ev evVar = this.d;
        if (evVar != null) {
            evVar.c = new pg2(lVar, evVar, (byte) 27);
        } else {
            ay ayVar = lVar.O;
            if (ayVar != null) {
                ayVar.a(true);
            }
        }
        f21.t(lVar.P, Uri.parse(str), true, true, false, evVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
