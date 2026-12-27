// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y99 extends ine {
    public final /* synthetic */ int a;
    public final /* synthetic */ bqd b;
    public final /* synthetic */ vxa c;

    public y99(vxa vxaVar, int i, bqd bqdVar) {
        this.c = vxaVar;
        this.a = i;
        this.b = bqdVar;
    }

    @Override // ine
    public final void a(ArrayList arrayList) {
        vxa vxaVar = this.c;
        jfb jfbVar = vxaVar.e;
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
        jfbVar.l(arrayList2);
        la9 currentPage = vxaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? jfbVar.f(currentPage.e.d) + 1 : 0;
            vxaVar.n.g(0.0f, f, f);
        }
    }

    @Override // ine
    public final void b(View view, int i, int i2) {
        kfb kfbVar;
        boolean z;
        la9 la9Var = (la9) view;
        vxa vxaVar = this.c;
        jfb jfbVar = vxaVar.e;
        if (i2 == 0) {
            kfbVar = vxaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                jfbVar.getClass();
            } else if (i3 < jfbVar.d().size()) {
                kfbVar = jfbVar.e(((TL_stars.TL_starGiftCollection) jfbVar.d().get(i3)).collection_id);
                z = true;
            }
            kfbVar = null;
            z = true;
        }
        la9Var.d = z;
        la9Var.e = kfbVar;
        if (kfbVar != null) {
            kfbVar.a();
        }
        la9Var.g(false);
        LinearLayout linearLayout = la9Var.H;
        if (linearLayout != null) {
            linearLayout.setVisibility(la9Var.a.e.h() ? 0 : 8);
        }
        la9Var.setVisibleHeight(vxaVar.c0);
        la9Var.setHasTabs(!jfbVar.d().isEmpty());
    }

    @Override // ine
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // ine
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        bqd bqdVar = this.b;
        vxa vxaVar = this.c;
        la9 la9Var = new la9(vxaVar, i2, bqdVar);
        da5 da5Var = vxaVar.S;
        if (da5Var != null) {
            da5Var.b(la9Var.f);
        }
        return la9Var;
    }

    @Override // ine
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // ine
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // ine
    public final CharSequence g(int i) {
        if (i == 0) {
            return oo6.M0(2131750126, null);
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

    @Override // ine
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
