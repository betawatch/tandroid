// default package

import android.os.SystemClock;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z38 implements RequestDelegate {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ zwd c;
    public final /* synthetic */ String d;
    public final /* synthetic */ i48 e;

    public z38(i48 i48Var, boolean z, byte[] bArr, zwd zwdVar, String str) {
        this.e = i48Var;
        this.a = z;
        this.b = bArr;
        this.c = zwdVar;
        this.d = str;
    }

    public final void a() {
        int i;
        hm5 hm5Var;
        hm5 hm5Var2;
        int i2;
        i48 i48Var = this.e;
        if (i48Var.c0 == null) {
            return;
        }
        if (!this.a) {
            i2 = ((e) i48Var).currentAccount;
            yhf h = yhf.h(i2);
            byte[] bArr = this.b;
            byte[] bArr2 = this.e.i1;
            h.p0 = SystemClock.elapsedRealtime();
            h.n0 = bArr;
            h.o0 = bArr2;
        }
        pm.x1(this.e.c0[0]);
        i48 i48Var2 = this.e;
        i48Var2.j1 = true;
        long j = i48Var2.c;
        i48 i48Var3 = new i48(j == 0 ? 8 : 0, j, i48Var2.h, i48Var2.r, i48Var2.d, i48Var2.e, i48Var2.n, i48Var2.H, i48Var2.N);
        i48 i48Var4 = this.e;
        i48Var3.h1 = i48Var4.h1;
        i = ((e) i48Var4).currentAccount;
        ((e) i48Var3).currentAccount = i;
        i48 i48Var5 = this.e;
        i48Var3.i1 = i48Var5.i1;
        i48Var3.g1 = i48Var5.g1;
        i48Var3.f1 = i48Var5.f1;
        i48Var3.G1 = i48Var5.G1;
        hm5Var = ((e) i48Var5).parentLayout;
        if (hm5Var != null) {
            hm5Var2 = ((e) this.e).parentLayout;
            if (((ActionBarLayout) hm5Var2).i()) {
                this.e.l1 = i48Var3;
                return;
            }
        }
        this.e.presentFragment(i48Var3, true);
    }

    public final void b() {
        int i;
        kzd kzdVar = new kzd();
        i48 i48Var = this.e;
        oed oedVar = i48Var.N;
        rlc rlcVar = oedVar.current_algo;
        if (rlcVar instanceof slc) {
            long j = oedVar.srp_id;
            byte[] bArr = oedVar.srp_B;
            kzdVar.password = x8i.d(this.b, j, bArr, (slc) rlcVar);
        }
        ped pedVar = new ped();
        kzdVar.new_settings = pedVar;
        pedVar.new_secure_settings = new xtc();
        xtc xtcVar = kzdVar.new_settings.new_secure_settings;
        xtcVar.secure_secret = new byte[0];
        xtcVar.secure_algo = new qtc();
        kzdVar.new_settings.new_secure_settings.secure_secret_id = 0L;
        i = ((e) i48Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(this.c, new w38(this, (byte) 2));
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        int i;
        if (bvbVar == null) {
            Utilities.e.b(new uc7((Object) this, tLObject, (Object) this.d, this.a, (byte) 9));
        } else {
            if (!"SRP_ID_INVALID".equals(bvbVar.text)) {
                pm.h3(new pq6((Object) this, this.a, (Object) bvbVar, (byte) 10));
                return;
            }
            ywd ywdVar = new ywd();
            i = ((e) this.e).currentAccount;
            ConnectionsManager.getInstance(i).sendRequest(ywdVar, new r91(this, this.a, (byte) 7), 8);
        }
    }
}
