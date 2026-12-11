// default package

import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zs extends na {
    public final /* synthetic */ at d;

    public zs(at atVar) {
        this.d = atVar;
    }

    @Override // df9
    public final int b() {
        return this.d.h.size();
    }

    @Override // df9
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i < 0 || i >= arrayList.size()) {
            return 0;
        }
        return ((ys) arrayList.get(i)).a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        if (i < 0 || i >= this.d.h.size()) {
            return;
        }
        ys ysVar = (ys) this.d.h.get(i);
        int i2 = i + 1;
        int i3 = 0;
        boolean z2 = i2 < this.d.h.size() && ((ys) this.d.h.get(i2)).a == ysVar.a;
        int i4 = zf9Var.f;
        if (i4 == 0) {
            ((yk5) zf9Var.a).setText(ysVar.c);
            return;
        }
        if (i4 == 2) {
            rtb rtbVar = (rtb) zf9Var.a;
            if (TextUtils.isEmpty(ysVar.c)) {
                rtbVar.setFixedSize(12);
                rtbVar.setText(null);
                return;
            } else {
                rtbVar.setFixedSize(0);
                rtbVar.setText(ysVar.c);
                return;
            }
        }
        if (i4 == 1) {
            ftb ftbVar = (ftb) zf9Var.a;
            byte b = ysVar.d;
            if (b == 1) {
                z = this.d.d.keep_archived_unmuted;
                ftbVar.setCheckBoxIcon(0);
            } else if (b == 4) {
                z = this.d.d.keep_archived_folders;
                ftbVar.setCheckBoxIcon(0);
            } else {
                if (b != 7) {
                    return;
                }
                at atVar = this.d;
                boolean z3 = atVar.d.archive_and_mute_new_noncontact_peers;
                if (!atVar.getUserConfig().p() && !this.d.getMessagesController().n4.V0.f) {
                    i3 = R.drawable.permission_locked;
                }
                ftbVar.setCheckBoxIcon(i3);
                z = z3;
            }
            ftbVar.f(ysVar.c, z, z2);
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        at atVar = this.d;
        return new ie9(i == 0 ? new yk5(atVar.getParentActivity()) : i == 1 ? new ftb(atVar.getParentActivity()) : new rtb(atVar.getParentActivity()));
    }
}
