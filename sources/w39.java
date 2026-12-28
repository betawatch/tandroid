// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w39 extends lff {
    public boolean a;
    public final /* synthetic */ noa b;

    public w39(noa noaVar) {
        this.b = noaVar;
    }

    @Override // lff
    public final void a(ArrayList arrayList) {
        noa noaVar = this.b;
        sff sffVar = noaVar.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2 && intValue != 0) {
                arrayList2.add(num);
            }
        }
        int f = f(sffVar.getCurrentPosition());
        noaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            sffVar.g(0.0f, i2, i2);
        }
    }

    @Override // lff
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // lff
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // lff
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // lff
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((xdb) this.b.c.h.get(i - 1)).a;
    }

    @Override // lff
    public final CharSequence g(int i) {
        if (i == 0) {
            return ki6.M0(2131744239, null);
        }
        if (!this.a || i != e() - 1) {
            return ((xdb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) ki6.M0(2131744260, null));
        so2 so2Var = new so2(R.drawable.poll_add_plus, 0);
        so2Var.K = 0.8f;
        spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // lff
    public final int h(int i) {
        if (this.a && i == e() - 1) {
            return -1;
        }
        return i;
    }

    public final int i(int i) {
        if (i == 0) {
            return 0;
        }
        int c = this.b.c.c(i);
        if (c == -1) {
            return -1;
        }
        return c + 1;
    }
}
