// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xb9 extends g4d {
    public boolean a;
    public final /* synthetic */ gya b;

    public xb9(gya gyaVar) {
        this.b = gyaVar;
    }

    @Override // g4d
    public final void a(ArrayList arrayList) {
        gya gyaVar = this.b;
        n4d n4dVar = gyaVar.b;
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
        int f = f(n4dVar.getCurrentPosition());
        gyaVar.c.e(arrayList2);
        if (f >= 0) {
            int i2 = i(f);
            n4dVar.g(0.0f, i2, i2);
        }
    }

    @Override // g4d
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return (this.a && i == e() - 1) ? false : true;
    }

    @Override // g4d
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        return new View(this.b.getContext());
    }

    @Override // g4d
    public final int e() {
        return this.b.c.h.size() + 1 + (this.a ? 1 : 0);
    }

    @Override // g4d
    public final int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.a && i == e() - 1) {
            return -1;
        }
        return ((oob) this.b.c.h.get(i - 1)).a;
    }

    @Override // g4d
    public final CharSequence g(int i) {
        if (i == 0) {
            return uo6.M0(2131744239, null);
        }
        if (!this.a || i != e() - 1) {
            return ((oob) this.b.c.h.get(i - 1)).b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("+ ");
        spannableStringBuilder.append((CharSequence) uo6.M0(2131744260, null));
        nr2 nr2Var = new nr2(R.drawable.poll_add_plus, 0);
        nr2Var.K = 0.8f;
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        return spannableStringBuilder;
    }

    @Override // g4d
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

    @Override // g4d
    public final void b(View view, int i, int i2) {
    }
}
