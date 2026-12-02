// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wy8 extends ooc {
    public final /* synthetic */ int a;
    public final /* synthetic */ stb b;
    public final /* synthetic */ rla c;

    public wy8(rla rlaVar, int i, stb stbVar) {
        this.c = rlaVar;
        this.a = i;
        this.b = stbVar;
    }

    @Override // ooc
    public final void a(ArrayList arrayList) {
        rla rlaVar = this.c;
        py8 py8Var = rlaVar.R;
        s2b s2bVar = rlaVar.e;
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
        s2bVar.getClass();
        HashMap hashMap = new HashMap();
        ArrayList arrayList3 = s2bVar.e;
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
        s2bVar.j();
        kz8 currentPage = rlaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? s2bVar.f(currentPage.e.d) + 1 : 0;
            rlaVar.n.f(0.0f, f, f);
        }
        ol.r(py8Var);
        ol.e3(py8Var, 1000L);
    }

    @Override // ooc
    public final void b(View view, int i, int i2) {
        t2b t2bVar;
        boolean z;
        kz8 kz8Var = (kz8) view;
        rla rlaVar = this.c;
        s2b s2bVar = rlaVar.e;
        if (i2 == 0) {
            t2bVar = rlaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                s2bVar.getClass();
            } else if (i3 < s2bVar.d().size()) {
                t2bVar = s2bVar.e(((TL_stars.TL_starGiftCollection) s2bVar.d().get(i3)).collection_id);
                z = true;
            }
            t2bVar = null;
            z = true;
        }
        kz8Var.d = z;
        kz8Var.e = t2bVar;
        if (t2bVar != null) {
            t2bVar.a();
        }
        kz8Var.f(false);
        LinearLayout linearLayout = kz8Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(kz8Var.a.e.h() ? 0 : 8);
        }
        kz8Var.setVisibleHeight(rlaVar.U);
        kz8Var.setHasTabs(!s2bVar.d().isEmpty());
    }

    @Override // ooc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // ooc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        stb stbVar = this.b;
        rla rlaVar = this.c;
        kz8 kz8Var = new kz8(rlaVar, i2, stbVar);
        e25 e25Var = rlaVar.O;
        if (e25Var != null) {
            e25Var.b(kz8Var.f);
        }
        return kz8Var;
    }

    @Override // ooc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // ooc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // ooc
    public final CharSequence g(int i) {
        if (i == 0) {
            return pf6.M0(2131750199, null);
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

    @Override // ooc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
