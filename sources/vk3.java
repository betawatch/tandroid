// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class vk3 extends jgf {
    public final int T;
    public final int U;
    public final boolean V;
    public final uk3 W;
    public final ArrayList X;
    public final ArrayList Y;
    public final ArrayList Z;
    public boolean a0;
    public boolean b0;
    public final SpannableStringBuilder c0;
    public int d0;
    public int e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public int i0;
    public int j0;
    public String k0;
    public final rk3 l0;
    public boolean m0;
    public final ik3 n0;

    public vk3(a89 a89Var, Context context, int i, int i2, boolean z, ave aveVar) {
        super(a89Var, context, i, 0, true, null, aveVar);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.l0 = new rk3(this, (byte) 0);
        this.m0 = true;
        this.n0 = new ik3(this, (byte) 1);
        this.w = new i82(this, (byte) 19);
        this.T = i;
        this.U = i2;
        this.V = z;
        this.W = new uk3(i, new rk3(this, (byte) 1));
        this.c0 = pm.I2(pm.S2(md6.M0(2131754130, null), -1, 0, new zf0(this, aveVar, context), null), true);
        O(false);
        ut6.e0(i).Q0(true);
    }

    public final void W() {
        boolean isEmpty = TextUtils.isEmpty(this.k0);
        a89 a89Var = this.d;
        if (isEmpty) {
            if (!this.m0) {
                if (a89Var != null) {
                    for (int i = 0; i < a89Var.getChildCount(); i++) {
                        if (!(a89Var.getChildAt(i) instanceof fl4)) {
                        }
                    }
                }
            }
            this.W.a();
            break;
        }
        if (this.h0 && !this.f0 && a89Var != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= a89Var.getChildCount()) {
                    break;
                }
                if (!(a89Var.getChildAt(i2) instanceof fl4)) {
                    i2++;
                } else if (this.h0 && !this.f0 && !TextUtils.isEmpty(this.k0)) {
                    X(true);
                }
            }
        }
        this.m0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X(boolean z) {
        this.f0 = true;
        int i = this.j0 + 1;
        this.j0 = i;
        uee ueeVar = new uee();
        ueeVar.broadcasts_only = false;
        int i2 = this.U;
        if (i2 != 0) {
            ueeVar.flags |= 1;
            ueeVar.folder_id = i2;
        }
        ueeVar.q = this.k0;
        ueeVar.limit = 25;
        ueeVar.filter = new jhc((byte) 2);
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.Z;
            if (!arrayList.isEmpty()) {
                n57 n57Var = (n57) b50.g(1, arrayList);
                ueeVar.offset_rate = this.i0;
                ueeVar.offset_id = n57Var.j1();
                if (n57Var.k.peer_id == null) {
                    ueeVar.offset_peer = new z2c();
                } else {
                    ueeVar.offset_peer = rd7.w1(i3).p1(n57Var.k.peer_id);
                }
                pm.i3(new ms1(this, i, ueeVar, z, (byte) 3), !z ? 800L : 0L);
                if (z) {
                    this.g0 = true;
                    t5e t5eVar = new t5e();
                    t5eVar.limit = 30;
                    t5eVar.bots = true;
                    t5eVar.q = this.k0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(t5eVar, new mc((byte) 0), new de2(this, t5eVar, (byte) 12));
                    return;
                }
                return;
            }
        }
        ueeVar.offset_rate = 0;
        ueeVar.offset_id = 0;
        ueeVar.offset_peer = new z2c();
        pm.i3(new ms1(this, i, ueeVar, z, (byte) 3), !z ? 800L : 0L);
        if (z) {
        }
    }
}
