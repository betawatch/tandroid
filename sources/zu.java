// default package

import android.net.Uri;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zu implements v7f {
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

    @Override // v7f
    public final Object run() {
        String str = this.b;
        if (!e21.g(Uri.parse(str), false, this.c)) {
            return Boolean.FALSE;
        }
        l lVar = this.a;
        ev evVar = this.d;
        if (evVar != null) {
            evVar.c = new og2(lVar, evVar, (byte) 27);
        } else {
            ay ayVar = lVar.O;
            if (ayVar != null) {
                ayVar.a(true);
            }
        }
        e21.t(lVar.P, Uri.parse(str), true, true, false, evVar, null, true, true, false, false);
        return Boolean.TRUE;
    }
}
