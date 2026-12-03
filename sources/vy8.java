// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vy8 extends noc {
    public final /* synthetic */ int a;
    public final /* synthetic */ rtb b;
    public final /* synthetic */ qla c;

    public vy8(qla qlaVar, int i, rtb rtbVar) {
        this.c = qlaVar;
        this.a = i;
        this.b = rtbVar;
    }

    @Override // noc
    public final void a(ArrayList arrayList) {
        qla qlaVar = this.c;
        oy8 oy8Var = qlaVar.R;
        r2b r2bVar = qlaVar.e;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2) {
                arrayList2.add(num);
            }
        }
        r2bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = r2bVar.e;
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj2;
            hashMap.put(Integer.valueOf(tL_starGiftCollection.collection_id), tL_starGiftCollection);
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            Integer num2 = (Integer) obj3;
            num2.getClass();
            TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) hashMap.get(num2);
            if (tL_starGiftCollection2 != null) {
                arrayList4.add(tL_starGiftCollection2);
            }
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        r2bVar.j();
        jz8 currentPage = qlaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? r2bVar.f(currentPage.e.d) + 1 : 0;
            qlaVar.n.f(0.0f, f, f);
        }
        ol.r(oy8Var);
        ol.e3(oy8Var, 1000L);
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
        s2b s2bVar;
        boolean z;
        jz8 jz8Var = (jz8) view;
        qla qlaVar = this.c;
        r2b r2bVar = qlaVar.e;
        if (i2 == 0) {
            s2bVar = qlaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                r2bVar.getClass();
            } else if (i3 < r2bVar.d().size()) {
                s2bVar = r2bVar.e(((TL_stars.TL_starGiftCollection) r2bVar.d().get(i3)).collection_id);
                z = true;
            }
            s2bVar = null;
            z = true;
        }
        jz8Var.d = z;
        jz8Var.e = s2bVar;
        if (s2bVar != null) {
            s2bVar.a();
        }
        jz8Var.f(false);
        LinearLayout linearLayout = jz8Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(jz8Var.a.e.h() ? 0 : 8);
        }
        jz8Var.setVisibleHeight(qlaVar.U);
        jz8Var.setHasTabs(!r2bVar.d().isEmpty());
    }

    @Override // noc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // noc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        rtb rtbVar = this.b;
        qla qlaVar = this.c;
        jz8 jz8Var = new jz8(qlaVar, i2, rtbVar);
        d25 d25Var = qlaVar.O;
        if (d25Var != null) {
            d25Var.b(jz8Var.f);
        }
        return jz8Var;
    }

    @Override // noc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // noc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // noc
    public final CharSequence g(int i) {
        if (i == 0) {
            return of6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(ol.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new om(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // noc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
