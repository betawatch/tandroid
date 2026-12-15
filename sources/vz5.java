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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vz5 extends fg9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final s4a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ zz5 n;

    public vz5(zz5 zz5Var) {
        this.n = zz5Var;
        s4a s4aVar = new s4a(false);
        this.e = s4aVar;
        s4aVar.a = new c65((Object) this, (byte) 15);
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        return hh9Var.f == 1;
    }

    @Override // lg9
    public final int b() {
        int size = this.c.size();
        s4a s4aVar = this.e;
        int size2 = s4aVar.d.size();
        int size3 = s4aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // lg9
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        CharSequence charSequence;
        long j;
        s4a s4aVar = this.e;
        ArrayList arrayList = s4aVar.d;
        ArrayList arrayList2 = s4aVar.e;
        int i2 = hh9Var.f;
        View view = hh9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((kj5) view).setText(ki6.M0(2131749273, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        mj5 mj5Var = (mj5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : bf2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = s4aVar.c;
                if (str.startsWith("@")) {
                    str = str.substring(1);
                }
                try {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) "@");
                    spannableStringBuilder.append((CharSequence) K);
                    int B1 = bm.B1(K, str);
                    if (B1 != -1) {
                        int length = str.length();
                        if (B1 == 0) {
                            length++;
                        } else {
                            B1++;
                        }
                        spannableStringBuilder.setSpan(new fs4(gyb.k6, null), B1, length + B1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = mj5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            mj5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                zz5 zz5Var = this.n;
                wo6 wo6Var = zz5Var.J1;
                if (wo6Var == null || wo6Var.h(j) < 0) {
                    mj5Var.c(zz5Var.V1.h(j) >= 0, j2 == j);
                    mj5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    mj5Var.c(true, j2 == j);
                    mj5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = mj5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        mj5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new mj5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            kj5 kj5Var = new kj5(context);
            izb.h(gyb.Y6, null, kj5Var);
            Drawable drawable = kj5Var.getResources().getDrawable(R.drawable.shadowdown);
            kj5Var.a = drawable;
            izb.x(kj5Var, drawable, gyb.Ii, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(kj5Var.getContext());
            kj5Var.b = textView;
            zu2.r(textView, 1, 14.0f);
            izb.X(textView, gyb.Ji, null);
            textView.setGravity((ki6.a0 ? 5 : 3) | 16);
            kj5Var.addView(textView, l3f.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = kj5Var;
        } else {
            view = new View(context);
        }
        return new qf9(view);
    }
}
