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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w56 extends on9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final pca e;
    public int f;
    public Runnable h;
    public final /* synthetic */ a66 n;

    public w56(a66 a66Var) {
        this.n = a66Var;
        pca pcaVar = new pca(false);
        this.e = pcaVar;
        pcaVar.a = new s55((Object) this, (byte) 19);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return qo9Var.f == 1;
    }

    @Override // un9
    public final int b() {
        int size = this.c.size();
        pca pcaVar = this.e;
        int size2 = pcaVar.d.size();
        int size3 = pcaVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // un9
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
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        CharSequence charSequence;
        long j;
        pca pcaVar = this.e;
        ArrayList arrayList = pcaVar.d;
        ArrayList arrayList2 = pcaVar.e;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((zo5) view).setText(oo6.M0(2131749194, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        bp5 bp5Var = (bp5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : xg2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = pcaVar.c;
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
                        spannableStringBuilder.setSpan(new yw4(fqd.k6, null), C1, length + C1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = bp5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            bp5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                a66 a66Var = this.n;
                dv6 dv6Var = a66Var.M1;
                if (dv6Var == null || dv6Var.h(j) < 0) {
                    bp5Var.c(a66Var.Y1.h(j) >= 0, j2 == j);
                    bp5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    bp5Var.c(true, j2 == j);
                    bp5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = bp5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        bp5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new bp5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            zo5 zo5Var = new zo5(context);
            hrd.h(fqd.Y6, null, zo5Var);
            Drawable drawable = zo5Var.getResources().getDrawable(R.drawable.shadowdown);
            zo5Var.a = drawable;
            hrd.x(zo5Var, drawable, fqd.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(zo5Var.getContext());
            zo5Var.b = textView;
            rw2.t(textView, 1, 14.0f);
            hrd.X(textView, fqd.Ji, null);
            textView.setGravity((oo6.a0 ? 5 : 3) | 16);
            zo5Var.addView(textView, hyg.d(-1, -1.0f, (oo6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = zo5Var;
        } else {
            view = new View(context);
        }
        return new zm9(view);
    }
}
