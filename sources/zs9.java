// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zs9 extends d01 {
    public static final /* synthetic */ int u1 = 0;
    public final zt1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public ws9 t1;

    public zs9(boolean z, Context context, krd krdVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, krdVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = ord.b5;
        paint.setColor(ord.u0(i, krdVar));
        G(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new vs9(this, context);
        zt1 zt1Var = new zt1((byte) 7, context, this);
        this.k1 = zt1Var;
        int i2 = this.v0;
        zt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(zt1Var, tzg.e(-1, -1, e38.D1));
        zt1Var.setAdapter(new wp0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                F0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(int i, Context context, x51 x51Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), x51Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(rx1 rx1Var, vh7 vh7Var) {
        int currentAccount = rx1Var.getCurrentAccount();
        Activity parentActivity = rx1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        z0(currentAccount, parentActivity, vh7.E0(vh7Var.k), false, vh7.o3(vh7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(vh7.o3(vh7Var.k) ? vh7Var.T0() : vh7Var.i1()))), x51.b0(rx1Var), rx1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(rx1 rx1Var, vh7 vh7Var, krd krdVar) {
        if (rx1Var != null) {
            int currentAccount = rx1Var.getCurrentAccount();
            Activity parentActivity = rx1Var.getParentActivity();
            long a = rx1Var.a();
            if (parentActivity == null) {
                return;
            }
            dad dadVar = new dad();
            byte[] bArr = vh7Var.R0;
            dadVar.random_id = bArr;
            dadVar.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(dadVar, new pu0(parentActivity, krdVar, a, bArr, rx1Var, vh7Var, currentAccount));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final x51 x51Var, final krd krdVar, byte[] bArr, String str, final qhe qheVar) {
        u9d u9dVar;
        if (context != null) {
            byte b = 0;
            final boolean[] zArr = {false};
            if (z) {
                xid xidVar = new xid();
                xidVar.peer = kq7.w1(i).n1(j);
                xidVar.id.addAll(arrayList);
                xidVar.option = bArr;
                xidVar.message = TextUtils.isEmpty(str) ? "" : str;
                u9dVar = xidVar;
            } else if (z2) {
                x1d x1dVar = new x1d();
                x1dVar.peer = kq7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    x1dVar.id = ((Integer) arrayList.get(0)).intValue();
                }
                x1dVar.message = TextUtils.isEmpty(str) ? "" : str;
                x1dVar.option = bArr;
                u9dVar = x1dVar;
            } else {
                u9d u9dVar2 = new u9d();
                u9dVar2.peer = kq7.w1(i).n1(j);
                u9dVar2.id.addAll(arrayList);
                u9dVar2.option = bArr;
                u9dVar2.message = TextUtils.isEmpty(str) ? "" : str;
                u9dVar = u9dVar2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(u9dVar, new oc(b), new jhe() { // from class: ts9
                @Override // jhe
                public final void a(Object obj, Object obj2) {
                    n7c n7cVar = (n7c) obj;
                    boolean z3 = n7cVar instanceof p7c;
                    boolean[] zArr2 = zArr;
                    qhe qheVar2 = qheVar;
                    if (!z3 && !(n7cVar instanceof o7c)) {
                        an.i3(new ps9((byte) 1, qheVar2, zArr2), 200L);
                        return;
                    }
                    zs9 zs9Var = new zs9(false, context, krdVar, j, z, z2, arrayList, null);
                    if (z3) {
                        zs9Var.E0((p7c) n7cVar);
                    } else if (n7cVar instanceof o7c) {
                        o7c o7cVar = (o7c) n7cVar;
                        View[] viewPages = zs9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof ys9) {
                            ((ys9) view).a(0);
                            zs9Var.b.post(new wg9(viewPages, o7cVar, (byte) 18));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof ys9) {
                            ((ys9) view2).a(1);
                        }
                    }
                    zs9Var.t1 = new sh8(zArr2, qheVar2, x51Var, false, (byte) 3);
                    zs9Var.m(new ps9((byte) 0, qheVar2, zArr2));
                    zs9Var.show();
                }
            });
        }
    }

    public final void E0(p7c p7cVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ys9) {
            ((ys9) view).a(0);
            this.b.post(new wg9(viewPages, p7cVar, (byte) 17));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ys9) {
            ((ys9) view2).a(1);
        }
    }

    public final void F0(tic ticVar) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ys9) {
            ((ys9) view).a(0);
            this.b.post(new wg9(viewPages, ticVar, (byte) 16));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ys9) {
            ((ys9) view2).a(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        u9d u9dVar;
        if (this.n1) {
            dad dadVar = new dad();
            dadVar.random_id = this.r1;
            dadVar.option = bArr;
            u9dVar = dadVar;
        } else {
            boolean z = this.o1;
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                xid xidVar = new xid();
                xidVar.peer = kq7.w1(this.a).n1(j);
                if (arrayList != null) {
                    xidVar.id.addAll(arrayList);
                }
                xidVar.message = str != null ? str : "";
                xidVar.option = bArr;
                u9dVar = xidVar;
            } else if (this.p1) {
                x1d x1dVar = new x1d();
                x1dVar.peer = kq7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    x1dVar.id = ((Integer) arrayList.get(0)).intValue();
                }
                x1dVar.message = str != null ? str : "";
                x1dVar.option = bArr;
                u9dVar = x1dVar;
            } else {
                u9d u9dVar2 = new u9d();
                u9dVar2.peer = kq7.w1(this.a).n1(j);
                if (arrayList != null) {
                    u9dVar2.id.addAll(arrayList);
                }
                u9dVar2.message = str != null ? str : "";
                u9dVar2.option = bArr;
                u9dVar = u9dVar2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(u9dVar, new rw0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override // d01
    public final void m0() {
        int i;
        Paint paint = this.l1;
        super.m0();
        try {
            int u0 = ord.u0(ord.b5, this.K0);
            if (paint.getColor() != u0) {
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.H0 >= 0 || (i = this.I0) != this.m1 || u0 == i) {
                return;
            }
            this.I0 = u0;
            this.m1 = u0;
            u0(u0);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        hh1 hh1Var;
        zt1 zt1Var = this.k1;
        if ((zt1Var.getCurrentView() instanceof ys9) && (hh1Var = ((ys9) zt1Var.getCurrentView()).n) != null) {
            an.x1(hh1Var);
        }
        if (zt1Var.getCurrentPosition() > 0) {
            zt1Var.E(zt1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override // d01
    public final boolean z() {
        if (this.k1.getCurrentView() instanceof ys9) {
            return !((ys9) r2).f.canScrollVertically(-1);
        }
        return true;
    }

    public zs9(Context context, krd krdVar, long j, byte[] bArr) {
        this(true, context, krdVar, j, false, false, null, bArr);
    }
}
