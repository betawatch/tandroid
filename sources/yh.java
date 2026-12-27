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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh implements m58, uk0, yfe, ve, OnFailureListener, z47 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yh(int i, o58 o58Var, fk fkVar, gk gkVar, TextView textView) {
        this.a = i;
        this.b = o58Var;
        this.c = fkVar;
        this.d = gkVar;
        this.e = textView;
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
        an.h3(new pv((fu6) this.b, (String) this.c, yk0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // z47
    public final void c(String str, ArrayList arrayList) {
        vxb vxbVar = (vxb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == vxbVar.O) {
            vxbVar.M = (byte) 1;
            vxbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y47 y47Var = (y47) obj;
                if (!hashSet.contains(y47Var.a)) {
                    hashSet.add(y47Var.a);
                    arrayList2.add(y47Var);
                }
            }
            if (arrayList2.isEmpty()) {
                vxbVar.x = null;
                vxbVar.y = true;
                vxbVar.f();
                return;
            }
            vxbVar.y = false;
            vxbVar.w = false;
            vxbVar.b();
            brb brbVar = vxbVar.d;
            if (brbVar != null) {
                brbVar.setVisibility(0);
            }
            vxbVar.d0 = an.M(10.0f);
            vxbVar.x = arrayList;
            vxbVar.e0 = 0;
            vxbVar.f0 = Integer.valueOf(str2.length());
            brb brbVar2 = vxbVar.d;
            if (brbVar2 != null) {
                brbVar2.invalidate();
            }
            la2 la2Var = vxbVar.f;
            if (la2Var != null) {
                la2Var.f();
            }
        }
    }

    @Override // m58
    public final void f(o58 o58Var, int i) {
        o58 o58Var2 = (o58) this.b;
        fk fkVar = (fk) this.c;
        gk gkVar = (gk) this.d;
        TextView textView = (TextView) this.e;
        dl.g(null, null, 0L, this.a, 3, o58Var2, fkVar, gkVar);
        dl.e(textView, o58Var2, fkVar, gkVar);
    }

    @Override // yfe
    public final Object h(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        vxa vxaVar = (vxa) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        bqd bqdVar = (bqd) this.e;
        View view = (View) obj;
        jfb jfbVar = vxaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || vxaVar.T) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= jfbVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) jfbVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) jfbVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = cm3.q(wp7.w1(i3).f2(vxaVar.c));
        boolean h = jfbVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        w66 K = w66.K(eVar, view);
        K.Z(new z99(vxaVar));
        K.l(R.drawable.menu_gift_add, oo6.M0(2131750116, null), new r99(vxaVar, (byte) 2), h);
        byte b = 1;
        K.l(R.drawable.msg_share, oo6.M0(2131750112, null), new pv(vxaVar, i3, q, tL_starGiftCollection, context, bqdVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, oo6.M0(2131750114, null), new s39(vxaVar, tL_starGiftCollection, (byte) 20), h);
        K.l(R.drawable.tabs_reorder, oo6.M0(2131750113, null), new r99(vxaVar, b), h);
        K.m(R.drawable.msg_delete, new q79(vxaVar, i, tL_starGiftCollection, b), oo6.M0(2131750115, null), h, true);
        vxaVar.N = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        mcb mcbVar = (mcb) this.b;
        Context context = (Context) this.c;
        bqd bqdVar = (bqd) this.d;
        xfe xfeVar = (xfe) this.e;
        mv0 mv0Var = mcbVar.k;
        il ilVar = il.b;
        if (mv0Var != null && mcbVar.t == ilVar) {
            dfVar.dismiss();
            mcbVar.k.run();
            return;
        }
        kcb kcbVar = (kcb) mcbVar.r.get(mcbVar.t);
        if (kcbVar != null) {
            hl hlVar = kcbVar.c;
            tfb u = tfb.u(this.a, mcbVar.t);
            hl m = u.e ? hl.m(u.m()) : null;
            if (m == null || hlVar.b <= m.b) {
                e31 e31Var = mcbVar.o;
                if (e31Var != null) {
                    e31Var.a(false);
                    mcbVar.o = null;
                }
                xfeVar.a(kcbVar, dfVar.h(i, true, true));
                return;
            }
            il ilVar2 = mcbVar.t;
            if (ilVar2 == il.a) {
                new mhb(context, bqdVar, hlVar.a(), 14, null, null, 0L).show();
            } else if (ilVar2 == ilVar) {
                new yjd(context, bqdVar, hlVar, null).show();
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        vlb vlbVar = (vlb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        wp8 wp8Var = (wp8) this.d;
        e91 e91Var = (e91) this.e;
        vlbVar.y = false;
        lk4.g(exc, true);
        if ((exc instanceof ot7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && vlbVar.isAttachedToWindow()) {
            an.i3(new iwa((Object) vlbVar, (Object) bitmap, i, (Object) wp8Var, (byte) 7), 2000L);
        } else {
            e91Var.a(new ArrayList());
        }
    }

    public /* synthetic */ yh(fu6 fu6Var, String str, String str2, String str3, int i) {
        this.b = fu6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ yh(vlb vlbVar, Bitmap bitmap, int i, wp8 wp8Var, e91 e91Var) {
        this.b = vlbVar;
        this.c = bitmap;
        this.a = i;
        this.d = wp8Var;
        this.e = e91Var;
    }

    public /* synthetic */ yh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
