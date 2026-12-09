// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zs extends oa {
    public final /* synthetic */ at d;

    public zs(at atVar) {
        this.d = atVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return (i == 2 || i == 0) ? false : true;
    }

    @Override // mf9
    public final int b() {
        return this.d.h.size();
    }

    @Override // mf9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((ys) arrayList.get(i)).a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        ys ysVar = (ys) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((ys) this.d.h.get(i2)).a == ysVar.a;
        int i4 = ig9Var.f;
        if (i4 == 0) {
            ((zk5) ig9Var.a).setText(ysVar.c);
            return;
        }
        if (i4 == 2) {
            wtb wtbVar = (wtb) ig9Var.a;
            if (TextUtils.isEmpty(ysVar.c)) {
                wtbVar.setFixedSize(12);
                wtbVar.setText(null);
                return;
            } else {
                wtbVar.setFixedSize(0);
                wtbVar.setText(ysVar.c);
                return;
            }
        }
        if (i4 == 1) {
            ktb ktbVar = (ktb) ig9Var.a;
            byte b = ysVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                ktbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                ktbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                at atVar = this.d;
                boolean z3 = atVar.d.archive_and_mute_new_noncontact_peers;
                if (!atVar.getUserConfig().p() && !this.d.getMessagesController().n4.W0.f) {
                    i3 = R.drawable.permission_locked;
                }
                ktbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            ktbVar.f(ysVar.c, z, z2);
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        at atVar = this.d;
        return new re9(i == 0 ? new zk5(atVar.getParentActivity()) : i == 1 ? new ktb(atVar.getParentActivity()) : new wtb(atVar.getParentActivity()));
    }
}
