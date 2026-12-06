// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y05 extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new y05());
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        haa haaVar = (haa) view;
        haaVar.setUser((TLRPC.User) yfcVar.H);
        CharSequence charSequence = yfcVar.n;
        if (charSequence != null) {
            haaVar.setSubtitle(charSequence);
            haaVar.setSubtitleColorKey(svb.r5);
        }
        haaVar.setOptions(yfcVar.E);
        haaVar.setDivider(z);
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        haa haaVar = new haa(context, false, false, nvbVar, false);
        haaVar.setCellBackgroundVisible(false);
        return haaVar;
    }
}
