// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ys extends be9 {
    public final Context c;
    public final /* synthetic */ zs d;

    public ys(zs zsVar, Context context) {
        this.d = zsVar;
        this.c = context;
    }

    @Override // be9
    public final boolean D(ef9 ef9Var) {
        return ef9Var.f == 0;
    }

    @Override // ie9
    public final int b() {
        return this.d.H;
    }

    @Override // ie9
    public final int d(int i) {
        zs zsVar = this.d;
        if (i >= zsVar.y && i < zsVar.E) {
            return 0;
        }
        if (i == zsVar.F) {
            return 1;
        }
        return (i == zsVar.G || i == zsVar.x) ? 2 : 0;
    }

    @Override // ie9
    public final void t(ef9 ef9Var, int i) {
        int i2;
        View view = ef9Var.a;
        zs zsVar = this.d;
        ArrayList arrayList = zsVar.h;
        if (d(i) != 0) {
            if (d(i) == 2) {
                atb atbVar = (atb) view;
                if (i == zsVar.x) {
                    atbVar.setTopPadding(17);
                    atbVar.setBottomPadding(10);
                    atbVar.setText(fg6.M0(zsVar.I == 5 ? 2131754120 : 2131754109, null));
                    return;
                } else {
                    atbVar.setTopPadding(10);
                    atbVar.setBottomPadding(17);
                    atbVar.setText(null);
                    return;
                }
            }
            return;
        }
        int i3 = i - zsVar.y;
        ws wsVar = (ws) view;
        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
        wsVar.b(stickerSetCovered, i3 != arrayList.size() - 1);
        u29 u29Var = wsVar.f;
        i2 = ((e) zsVar).currentAccount;
        boolean D0 = yw6.d0(i2).D0(stickerSetCovered.set.id, true);
        wsVar.a(D0, false, false);
        qm6 qm6Var = zsVar.a;
        if (D0) {
            qm6Var.l(stickerSetCovered.set.id);
            if (u29Var != null) {
                u29Var.a(false, false);
            }
        } else {
            boolean z = qm6Var.h(stickerSetCovered.set.id) >= 0;
            if (u29Var != null) {
                u29Var.a(z, false);
            }
        }
        wsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
    }

    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i == 0) {
            ws wsVar = new ws(context, true);
            qwb.h(svb.d6, null, wsVar);
            view = wsVar;
        } else if (i == 1) {
            view = new kf6(context);
        } else if (i == 2) {
            view = new atb(context);
        }
        view.setLayoutParams(new qe9(-1, -2));
        return new md9(view);
    }
}
