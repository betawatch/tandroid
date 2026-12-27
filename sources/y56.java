// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class y56 extends no9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final oda e;
    public int f;
    public Runnable h;
    public final /* synthetic */ c66 n;

    public y56(c66 c66Var) {
        this.n = c66Var;
        oda odaVar = new oda(false);
        this.e = odaVar;
        odaVar.a = new t55((Object) this, (byte) 19);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return pp9Var.f == 1;
    }

    @Override // to9
    public final int b() {
        int size = this.c.size();
        oda odaVar = this.e;
        int size2 = odaVar.d.size();
        int size3 = odaVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // to9
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.f - 1) {
            return 4;
        }
        return i + (-1) == this.e.d.size() + this.c.size() ? 0 : 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0095, code lost:
    
        if (r13.toString().startsWith("@" + r6) == false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec  */
    @Override // to9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pp9 pp9Var, int i) {
        CharSequence charSequence;
        long j;
        oda odaVar = this.e;
        ArrayList arrayList = odaVar.d;
        ArrayList arrayList2 = odaVar.e;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((bp5) view).setText(qo6.M0(2131749194, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        dp5 dp5Var = (dp5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : yg2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = odaVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int C1 = an.C1(K, str);
                    if (C1 != -1) {
                        int length = str.length();
                        if (C1 == 0) {
                            length++;
                        } else {
                            C1++;
                        }
                        spannableStringBuilder.setSpan(new zw4(ord.k6, null), C1, length + C1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = dp5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            dp5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                c66 c66Var = this.n;
                fv6 fv6Var = c66Var.M1;
                if (fv6Var == null || fv6Var.h(j) < 0) {
                    dp5Var.c(c66Var.Y1.h(j) >= 0, j2 == j);
                    dp5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    dp5Var.c(true, j2 == j);
                    dp5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = dp5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        dp5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new dp5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            bp5 bp5Var = new bp5(context);
            qsd.h(ord.Y6, null, bp5Var);
            Drawable drawable = bp5Var.getResources().getDrawable(R.drawable.shadowdown);
            bp5Var.a = drawable;
            qsd.x(bp5Var, drawable, ord.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(bp5Var.getContext());
            bp5Var.b = textView;
            sw2.t(textView, 1, 14.0f);
            qsd.X(textView, ord.Ji, null);
            textView.setGravity((qo6.a0 ? 5 : 3) | 16);
            bp5Var.addView(textView, tzg.d(-1, -1.0f, (qo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = bp5Var;
        } else {
            view = new View(context);
        }
        return new yn9(view);
    }
}
