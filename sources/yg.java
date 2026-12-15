// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg implements py7, lj0, wmc, vd, OnFailureListener, py6 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yg(int i, ry7 ry7Var, fj fjVar, gj gjVar, TextView textView) {
        this.a = i;
        this.b = ry7Var;
        this.c = fjVar;
        this.d = gjVar;
        this.e = textView;
    }

    @Override // lj0
    public final void b(qj0 qj0Var, List list) {
        bm.f3(new pu((xn6) this.b, (String) this.c, qj0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // wmc
    public final Object f(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        opa opaVar = (opa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        cyb cybVar = (cyb) this.e;
        View view = (View) obj;
        w6b w6bVar = opaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || opaVar.Q) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= w6bVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) w6bVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) w6bVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = si3.q(oj7.s1(i3).b2(opaVar.c));
        boolean h = w6bVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        v06 K = v06.K(eVar, view);
        K.Z(new w29(opaVar));
        byte b = 2;
        K.l(R.drawable.menu_gift_add, ki6.M0(2131750187, null), new o29(opaVar, b), h);
        K.l(R.drawable.msg_share, ki6.M0(2131750183, null), new pu(opaVar, i3, q, tL_starGiftCollection, context, cybVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, ki6.M0(2131750185, null), new zz8((Object) opaVar, (Object) tL_starGiftCollection, (byte) 6), h);
        K.l(R.drawable.tabs_reorder, ki6.M0(2131750184, null), new o29(opaVar, (byte) 1), h);
        K.m(R.drawable.msg_delete, new ly8(opaVar, i, tL_starGiftCollection, b), ki6.M0(2131750186, null), h, true);
        opaVar.K = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // py6
    public final void i(String str, ArrayList arrayList) {
        hpb hpbVar = (hpb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == hpbVar.L) {
            hpbVar.J = (byte) 1;
            hpbVar.K = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                oy6 oy6Var = (oy6) obj;
                if (!hashSet.contains(oy6Var.a)) {
                    hashSet.add(oy6Var.a);
                    arrayList2.add(oy6Var);
                }
            }
            if (arrayList2.isEmpty()) {
                hpbVar.x = null;
                hpbVar.y = true;
                hpbVar.f();
                return;
            }
            hpbVar.y = false;
            hpbVar.w = false;
            hpbVar.b();
            nib nibVar = hpbVar.d;
            if (nibVar != null) {
                nibVar.setVisibility(0);
            }
            hpbVar.a0 = bm.M(10.0f);
            hpbVar.x = arrayList;
            hpbVar.b0 = 0;
            hpbVar.c0 = Integer.valueOf(str2.length());
            nib nibVar2 = hpbVar.d;
            if (nibVar2 != null) {
                nibVar2.invalidate();
            }
            t82 t82Var = hpbVar.f;
            if (t82Var != null) {
                t82Var.f();
            }
        }
    }

    @Override // py7
    public final void k(ry7 ry7Var, int i) {
        ry7 ry7Var2 = (ry7) this.b;
        fj fjVar = (fj) this.c;
        gj gjVar = (gj) this.d;
        TextView textView = (TextView) this.e;
        dk.g(null, null, 0L, this.a, 3, ry7Var2, fjVar, gjVar);
        dk.e(textView, ry7Var2, fjVar, gjVar);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        z3b z3bVar = (z3b) this.b;
        Context context = (Context) this.c;
        cyb cybVar = (cyb) this.d;
        vmc vmcVar = (vmc) this.e;
        du0 du0Var = z3bVar.k;
        jk jkVar = jk.b;
        if (du0Var != null && z3bVar.t == jkVar) {
            deVar.dismiss();
            z3bVar.k.run();
            return;
        }
        x3b x3bVar = (x3b) z3bVar.r.get(z3bVar.t);
        if (x3bVar != null) {
            ik ikVar = x3bVar.c;
            g7b u = g7b.u(this.a, z3bVar.t);
            ik m = u.e ? ik.m(u.m()) : null;
            if (m == null || ikVar.b <= m.b) {
                u11 u11Var = z3bVar.o;
                if (u11Var != null) {
                    u11Var.a(false);
                    z3bVar.o = null;
                }
                vmcVar.a(x3bVar, deVar.h(i, true, true));
                return;
            }
            jk jkVar2 = z3bVar.t;
            if (jkVar2 == jk.a) {
                new b9b(context, cybVar, ikVar.a(), 14, null, null, 0L).show();
            } else if (jkVar2 == jkVar) {
                new asb(context, cybVar, ikVar, null).show();
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ldb ldbVar = (ldb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        xi8 xi8Var = (xi8) this.d;
        u71 u71Var = (u71) this.e;
        ldbVar.y = false;
        cg4.g(exc, true);
        if ((exc instanceof dn7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && ldbVar.isAttachedToWindow()) {
            bm.g3(new sla((Object) ldbVar, (Object) bitmap, i, (Object) xi8Var, (byte) 8), 2000L);
        } else {
            u71Var.a(new ArrayList());
        }
    }

    public /* synthetic */ yg(xn6 xn6Var, String str, String str2, String str3, int i) {
        this.b = xn6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ yg(ldb ldbVar, Bitmap bitmap, int i, xi8 xi8Var, u71 u71Var) {
        this.b = ldbVar;
        this.c = bitmap;
        this.a = i;
        this.d = xi8Var;
        this.e = u71Var;
    }

    public /* synthetic */ yg(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
