// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xa9 extends xoe {
    public final /* synthetic */ int a;
    public final /* synthetic */ krd b;
    public final /* synthetic */ uya c;

    public xa9(uya uyaVar, int i, krd krdVar) {
        this.c = uyaVar;
        this.a = i;
        this.b = krdVar;
    }

    @Override // xoe
    public final void a(ArrayList arrayList) {
        uya uyaVar = this.c;
        igb igbVar = uyaVar.e;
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
        igbVar.l(arrayList2);
        kb9 currentPage = uyaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? igbVar.f(currentPage.e.d) + 1 : 0;
            uyaVar.n.g(0.0f, f, f);
        }
    }

    @Override // xoe
    public final void b(View view, int i, int i2) {
        jgb jgbVar;
        boolean z;
        kb9 kb9Var = (kb9) view;
        uya uyaVar = this.c;
        igb igbVar = uyaVar.e;
        if (i2 == 0) {
            jgbVar = uyaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                igbVar.getClass();
            } else if (i3 < igbVar.d().size()) {
                jgbVar = igbVar.e(((TL_stars.TL_starGiftCollection) igbVar.d().get(i3)).collection_id);
                z = true;
            }
            jgbVar = null;
            z = true;
        }
        kb9Var.d = z;
        kb9Var.e = jgbVar;
        if (jgbVar != null) {
            jgbVar.a();
        }
        kb9Var.g(false);
        LinearLayout linearLayout = kb9Var.H;
        if (linearLayout != null) {
            linearLayout.setVisibility(kb9Var.a.e.h() ? 0 : 8);
        }
        kb9Var.setVisibleHeight(uyaVar.c0);
        kb9Var.setHasTabs(!igbVar.d().isEmpty());
    }

    @Override // xoe
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // xoe
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        krd krdVar = this.b;
        uya uyaVar = this.c;
        kb9 kb9Var = new kb9(uyaVar, i2, krdVar);
        ea5 ea5Var = uyaVar.S;
        if (ea5Var != null) {
            ea5Var.b(kb9Var.f);
        }
        return kb9Var;
    }

    @Override // xoe
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // xoe
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // xoe
    public final CharSequence g(int i) {
        if (i == 0) {
            return qo6.M0(2131750126, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(an.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new ao(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // xoe
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
