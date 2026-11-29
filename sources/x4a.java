// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x4a implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ a8 b;
    public final /* synthetic */ a8 c;
    public final /* synthetic */ a8 d;
    public final /* synthetic */ a8 e;
    public final /* synthetic */ a8 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ a8 n;
    public final /* synthetic */ a8 r;
    public final /* synthetic */ Object s;

    public /* synthetic */ x4a(a8 a8Var, vza vzaVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = vzaVar;
        this.c = a8Var2;
        this.d = a8Var3;
        this.e = a8Var4;
        this.f = a8Var5;
        this.h = z;
        this.n = a8Var6;
        this.r = a8Var7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a8 a8Var = this.r;
        a8 a8Var2 = this.n;
        boolean z = this.h;
        a8 a8Var3 = this.f;
        a8 a8Var4 = this.e;
        a8 a8Var5 = this.d;
        a8 a8Var6 = this.c;
        Object obj = this.s;
        a8 a8Var7 = this.b;
        switch (b) {
            case 0:
                vza vzaVar = ((y4a) obj).c.T1;
                a8Var7.j(nd6.M0(vzaVar.e ? 2131750124 : 2131750125, null), vzaVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                a8Var6.setChecked(TLObject.hasFlag(vzaVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(vzaVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(vzaVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(vzaVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(vzaVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(vzaVar.g, 512));
                    break;
                }
                break;
            default:
                vza vzaVar2 = (vza) obj;
                if (a8Var7 != null) {
                    a8Var7.j(nd6.M0(vzaVar2.e ? 2131750124 : 2131750125, null), vzaVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(vzaVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(vzaVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(vzaVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(vzaVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(vzaVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(vzaVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ x4a(y4a y4aVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = y4aVar;
        this.b = a8Var;
        this.c = a8Var2;
        this.d = a8Var3;
        this.e = a8Var4;
        this.f = a8Var5;
        this.h = z;
        this.n = a8Var6;
        this.r = a8Var7;
    }
}
