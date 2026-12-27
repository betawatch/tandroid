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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh implements a68, uk0, khe, ve, OnFailureListener, n57 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yh(int i, c68 c68Var, fk fkVar, gk gkVar, TextView textView) {
        this.a = i;
        this.b = c68Var;
        this.c = fkVar;
        this.d = gkVar;
        this.e = textView;
    }

    @Override // uk0
    public final void b(yk0 yk0Var, List list) {
        an.h3(new pv((hu6) this.b, (String) this.c, yk0Var, list, (String) this.d, (String) this.e, this.a));
    }

    @Override // n57
    public final void c(String str, ArrayList arrayList) {
        czb czbVar = (czb) this.b;
        String str2 = (String) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        if (this.a == czbVar.O) {
            czbVar.M = (byte) 1;
            czbVar.N = str2;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                m57 m57Var = (m57) obj;
                if (!hashSet.contains(m57Var.a)) {
                    hashSet.add(m57Var.a);
                    arrayList2.add(m57Var);
                }
            }
            if (arrayList2.isEmpty()) {
                czbVar.x = null;
                czbVar.y = true;
                czbVar.f();
                return;
            }
            czbVar.y = false;
            czbVar.w = false;
            czbVar.b();
            asb asbVar = czbVar.d;
            if (asbVar != null) {
                asbVar.setVisibility(0);
            }
            czbVar.d0 = an.M(10.0f);
            czbVar.x = arrayList;
            czbVar.e0 = 0;
            czbVar.f0 = Integer.valueOf(str2.length());
            asb asbVar2 = czbVar.d;
            if (asbVar2 != null) {
                asbVar2.invalidate();
            }
            ma2 ma2Var = czbVar.f;
            if (ma2Var != null) {
                ma2Var.f();
            }
        }
    }

    @Override // a68
    public final void f(c68 c68Var, int i) {
        c68 c68Var2 = (c68) this.b;
        fk fkVar = (fk) this.c;
        gk gkVar = (gk) this.d;
        TextView textView = (TextView) this.e;
        dl.g(null, null, 0L, this.a, 3, c68Var2, fkVar, gkVar);
        dl.e(textView, c68Var2, fkVar, gkVar);
    }

    @Override // khe
    public final Object h(Integer num, Object obj) {
        int i;
        TL_stars.TL_starGiftCollection tL_starGiftCollection;
        uya uyaVar = (uya) this.b;
        e eVar = (e) this.c;
        Context context = (Context) this.d;
        krd krdVar = (krd) this.e;
        View view = (View) obj;
        igb igbVar = uyaVar.e;
        if (num.intValue() == -1 || num.intValue() == -2 || num.intValue() == 0 || uyaVar.T) {
            return Boolean.FALSE;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= igbVar.d().size()) {
                i = -1;
                tL_starGiftCollection = null;
                break;
            }
            if (((TL_stars.TL_starGiftCollection) igbVar.d().get(i2)).collection_id == num.intValue()) {
                i = i2;
                tL_starGiftCollection = (TL_stars.TL_starGiftCollection) igbVar.d().get(i2);
                break;
            }
            i2++;
        }
        int i3 = this.a;
        String q = dm3.q(kq7.w1(i3).f2(uyaVar.c));
        boolean h = igbVar.h();
        if (TextUtils.isEmpty(q) && !h) {
            return Boolean.FALSE;
        }
        y66 K = y66.K(eVar, view);
        K.Z(new ya9(uyaVar));
        K.l(R.drawable.menu_gift_add, qo6.M0(2131750116, null), new qa9(uyaVar, (byte) 2), h);
        byte b = 1;
        K.l(R.drawable.msg_share, qo6.M0(2131750112, null), new pv(uyaVar, i3, q, tL_starGiftCollection, context, krdVar, eVar), !TextUtils.isEmpty(q));
        K.l(R.drawable.msg_edit, qo6.M0(2131750114, null), new g49(uyaVar, tL_starGiftCollection, (byte) 23), h);
        K.l(R.drawable.tabs_reorder, qo6.M0(2131750113, null), new qa9(uyaVar, b), h);
        K.m(R.drawable.msg_delete, new p89(uyaVar, i, tL_starGiftCollection, b), qo6.M0(2131750115, null), h, true);
        uyaVar.N = K;
        K.c0();
        return Boolean.TRUE;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        ldb ldbVar = (ldb) this.b;
        Context context = (Context) this.c;
        krd krdVar = (krd) this.d;
        jhe jheVar = (jhe) this.e;
        mv0 mv0Var = ldbVar.k;
        il ilVar = il.b;
        if (mv0Var != null && ldbVar.t == ilVar) {
            dfVar.dismiss();
            ldbVar.k.run();
            return;
        }
        jdb jdbVar = (jdb) ldbVar.r.get(ldbVar.t);
        if (jdbVar != null) {
            hl hlVar = jdbVar.c;
            sgb u = sgb.u(this.a, ldbVar.t);
            hl m = u.e ? hl.m(u.m()) : null;
            if (m == null || hlVar.b <= m.b) {
                f31 f31Var = ldbVar.o;
                if (f31Var != null) {
                    f31Var.a(false);
                    ldbVar.o = null;
                }
                jheVar.a(jdbVar, dfVar.h(i, true, true));
                return;
            }
            il ilVar2 = ldbVar.t;
            if (ilVar2 == il.a) {
                new lib(context, krdVar, hlVar.a(), 14, null, null, 0L).show();
            } else if (ilVar2 == ilVar) {
                new hld(context, krdVar, hlVar, null).show();
            }
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        umb umbVar = (umb) this.b;
        Bitmap bitmap = (Bitmap) this.c;
        int i = this.a;
        wq8 wq8Var = (wq8) this.d;
        f91 f91Var = (f91) this.e;
        umbVar.y = false;
        mk4.g(exc, true);
        if ((exc instanceof cu7) && exc.getMessage() != null && exc.getMessage().contains("segmentation optional module to be downloaded") && umbVar.isAttachedToWindow()) {
            an.i3(new ixa((Object) umbVar, (Object) bitmap, i, (Object) wq8Var, (byte) 7), 2000L);
        } else {
            f91Var.a(new ArrayList());
        }
    }

    public /* synthetic */ yh(hu6 hu6Var, String str, String str2, String str3, int i) {
        this.b = hu6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.a = i;
    }

    public /* synthetic */ yh(umb umbVar, Bitmap bitmap, int i, wq8 wq8Var, f91 f91Var) {
        this.b = umbVar;
        this.c = bitmap;
        this.a = i;
        this.d = wq8Var;
        this.e = f91Var;
    }

    public /* synthetic */ yh(Object obj, Object obj2, int i, Object obj3, Object obj4) {
        this.b = obj;
        this.a = i;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
