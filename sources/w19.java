// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w19 extends dqc {
    public boolean a;
    public final /* synthetic */ dna b;

    public w19(dna dnaVar) {
        this.b = dnaVar;
    }

    @Override // dqc
    public final void a(ArrayList arrayList) {
        dna dnaVar = this.b;
        lqc lqcVar = dnaVar.b;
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
        int f = f(lqcVar.getCurrentPosition());
        dnaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            lqcVar.f(0.0f, i2, i2);
        }
    }

    @Override // dqc
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // dqc
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // dqc
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // dqc
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((gdb) this.b.c.h.get(i - 1)).a;
    }

    @Override // dqc
    public final CharSequence g(int i) {
        if (i == 0) {
            return ag6.M0(2131744384, null);
        }
        if (!this.a || i != e() - 1) {
            return ((gdb) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) ag6.M0(2131744405, null));
        no2 no2Var = new no2(R.drawable.poll_add_plus, 0);
        no2Var.H = 0.8f;
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // dqc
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

    @Override // dqc
    public final void b(View view, int i, int i2) {
    }
}
