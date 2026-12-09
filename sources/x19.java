// default package

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x19 extends erc {
    public final /* synthetic */ int a;
    public final /* synthetic */ iwb b;
    public final /* synthetic */ goa c;

    public x19(goa goaVar, int i, iwb iwbVar) {
        this.c = goaVar;
        this.a = i;
        this.b = iwbVar;
    }

    @Override // erc
    public final void a(ArrayList arrayList) {
        goa goaVar = this.c;
        i5b i5bVar = goaVar.e;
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
        i5bVar.l(arrayList2);
        k29 currentPage = goaVar.getCurrentPage();
        if (currentPage != null) {
            int f = currentPage.d ? i5bVar.f(currentPage.e.d) + 1 : 0;
            goaVar.n.f(0.0f, f, f);
        }
    }

    @Override // erc
    public final void b(View view, int i, int i2) {
        j5b j5bVar;
        boolean z;
        k29 k29Var = (k29) view;
        goa goaVar = this.c;
        i5b i5bVar = goaVar.e;
        if (i2 == 0) {
            j5bVar = goaVar.d;
            z = false;
        } else {
            int i3 = i - 1;
            if (i3 < 0) {
                i5bVar.getClass();
            } else if (i3 < i5bVar.d().size()) {
                j5bVar = i5bVar.e(((TL_stars.TL_starGiftCollection) i5bVar.d().get(i3)).collection_id);
                z = true;
            }
            j5bVar = null;
            z = true;
        }
        k29Var.d = z;
        k29Var.e = j5bVar;
        if (j5bVar != null) {
            j5bVar.a();
        }
        k29Var.g(false);
        LinearLayout linearLayout = k29Var.E;
        if (linearLayout != null) {
            linearLayout.setVisibility(k29Var.a.e.h() ? 0 : 8);
        }
        k29Var.setVisibleHeight(goaVar.W);
        k29Var.setHasTabs(!i5bVar.d().isEmpty());
    }

    @Override // erc
    public final boolean c(int i) {
        return i != 0;
    }

    @Override // erc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        iwb iwbVar = this.b;
        goa goaVar = this.c;
        k29 k29Var = new k29(goaVar, i2, iwbVar);
        y35 y35Var = goaVar.P;
        if (y35Var != null) {
            y35Var.b(k29Var.f);
        }
        return k29Var;
    }

    @Override // erc
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override // erc
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override // erc
    public final CharSequence g(int i) {
        if (i == 0) {
            return kh6.M0(2131750200, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(bm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new bn(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override // erc
    public final int h(int i) {
        return i == 0 ? 0 : 1;
    }
}
