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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y46 extends an9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final ica e;
    public int f;
    public Runnable h;
    public final /* synthetic */ c56 n;

    public y46(c56 c56Var) {
        this.n = c56Var;
        ica icaVar = new ica(false);
        this.e = icaVar;
        icaVar.a = new qa5((Object) this, (byte) 15);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return co9Var.f == 1;
    }

    @Override // gn9
    public final int b() {
        int size = this.c.size();
        ica icaVar = this.e;
        int size2 = icaVar.d.size();
        int size3 = icaVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // gn9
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
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        CharSequence charSequence;
        long j;
        ica icaVar = this.e;
        ArrayList arrayList = icaVar.d;
        ArrayList arrayList2 = icaVar.e;
        int i2 = co9Var.f;
        View view = co9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((do5) view).setText(on6.M0(2131749237, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        fo5 fo5Var = (fo5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : dg2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = icaVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int B1 = cm.B1(K, str);
                    if (B1 != -1) {
                        int length = str.length();
                        if (B1 == 0) {
                            length++;
                        } else {
                            B1++;
                        }
                        spannableStringBuilder.setSpan(new bw4(j6c.k6, null), B1, length + B1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = fo5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            fo5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                c56 c56Var = this.n;
                cu6 cu6Var = c56Var.M1;
                if (cu6Var == null || cu6Var.h(j) < 0) {
                    fo5Var.c(c56Var.Y1.h(j) >= 0, j2 == j);
                    fo5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    fo5Var.c(true, j2 == j);
                    fo5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = fo5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        fo5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new fo5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            do5 do5Var = new do5(context);
            m7c.h(j6c.Y6, null, do5Var);
            Drawable drawable = do5Var.getResources().getDrawable(R.drawable.shadowdown);
            do5Var.a = drawable;
            m7c.x(do5Var, drawable, j6c.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(do5Var.getContext());
            do5Var.b = textView;
            xv2.t(textView, 1, 14.0f);
            m7c.X(textView, j6c.Ji, null);
            textView.setGravity((on6.a0 ? 5 : 3) | 16);
            do5Var.addView(textView, zdf.d(-1, -1.0f, (on6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = do5Var;
        } else {
            view = new View(context);
        }
        return new lm9(view);
    }
}
