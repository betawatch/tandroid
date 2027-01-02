// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ww9 extends jgf {
    public final int T;
    public final int U;
    public final ArrayList V;
    public final ArrayList W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a0;
    public final ArrayList b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public int f0;
    public int g0;
    public String h0;
    public final la3 i0;
    public final /* synthetic */ dk3 j0;
    public final /* synthetic */ mj3 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww9(mj3 mj3Var, a89 a89Var, Activity activity, int i, int i2, dk3 dk3Var) {
        super(a89Var, activity, i, 0, false, null, null);
        this.k0 = mj3Var;
        this.j0 = dk3Var;
        this.V = new ArrayList();
        this.W = new ArrayList();
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.b0 = new ArrayList();
        this.i0 = new la3((Object) this, (byte) 16);
        this.w = new i82(this, (byte) 20);
        this.T = i;
        this.U = i2;
        O(false);
    }

    @Override // jgf
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        ow9 ow9Var = this.k0.m0;
        ow9Var.e(this.c0 || this.d0 || (arrayList = this.V) == null || !arrayList.isEmpty() || (arrayList2 = this.W) == null || !arrayList2.isEmpty() || (arrayList3 = this.Y) == null || !arrayList3.isEmpty() || (arrayList4 = this.X) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.h0)) {
            ow9Var.d.setText(md6.M0(2131747703, null));
            ow9Var.e.setVisibility(8);
        } else {
            ow9Var.d.setText(md6.M0(2131747767, null));
            ow9Var.e.setVisibility(0);
            ow9Var.e.setText(md6.M0(2131747768, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(boolean z) {
        this.c0 = true;
        int i = this.g0 + 1;
        this.g0 = i;
        uee ueeVar = new uee();
        ueeVar.broadcasts_only = true;
        int i2 = this.U;
        if (i2 != 0) {
            ueeVar.flags |= 1;
            ueeVar.folder_id = i2;
        }
        ueeVar.q = this.h0;
        ueeVar.limit = 25;
        ueeVar.filter = new jhc((byte) 2);
        byte b = 0;
        int i3 = this.T;
        if (z) {
            ArrayList arrayList = this.V;
            if (!arrayList.isEmpty()) {
                n57 n57Var = (n57) b50.g(1, arrayList);
                ueeVar.offset_rate = this.f0;
                ueeVar.offset_id = n57Var.j1();
                if (n57Var.k.peer_id == null) {
                    ueeVar.offset_peer = new z2c();
                } else {
                    ueeVar.offset_peer = rd7.w1(i3).p1(n57Var.k.peer_id);
                }
                pm.i3(new ms1((Object) this, i, (Object) ueeVar, z, (byte) 4), !z ? 800L : 0L);
                if (z) {
                    this.d0 = true;
                    t5e t5eVar = new t5e();
                    t5eVar.limit = 20;
                    t5eVar.broadcasts = true;
                    t5eVar.q = this.h0;
                    ConnectionsManager.getInstance(i3).sendRequestTyped(t5eVar, new mc(b), new de2((Object) this, (Object) t5eVar, (byte) 13));
                    return;
                }
                return;
            }
        }
        ueeVar.offset_rate = 0;
        ueeVar.offset_id = 0;
        ueeVar.offset_peer = new z2c();
        pm.i3(new ms1((Object) this, i, (Object) ueeVar, z, (byte) 4), !z ? 800L : 0L);
        if (z) {
        }
    }

    public final void X() {
        ArrayList arrayList = new ArrayList();
        int i = this.T;
        ArrayList arrayList2 = rd7.w1(i).y;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-((krb) obj).id));
            if (O0 != null && lc2.V(O0) && lc2.t0(O0) && !lc2.r0(O0)) {
                arrayList.add(O0);
                if (arrayList.size() >= 100) {
                    break;
                }
            }
        }
        ArrayList arrayList3 = this.b0;
        arrayList3.clear();
        arrayList3.addAll(arrayList);
    }
}
