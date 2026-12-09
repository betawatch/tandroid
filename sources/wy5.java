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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wy5 extends gf9 {
    public ArrayList c = new ArrayList();
    public ArrayList d = new ArrayList();
    public final p3a e;
    public int f;
    public Runnable h;
    public final /* synthetic */ az5 n;

    public wy5(az5 az5Var) {
        this.n = az5Var;
        p3a p3aVar = new p3a(false);
        this.e = p3aVar;
        p3aVar.a = new c35((Object) this, (byte) 16);
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        return ig9Var.f == 1;
    }

    @Override // mf9
    public final int b() {
        int size = this.c.size();
        p3a p3aVar = this.e;
        int size2 = p3aVar.d.size();
        int size3 = p3aVar.e.size();
        int i = size + size2;
        if (size3 != 0) {
            i += size3 + 1;
        }
        int i2 = i + 2;
        this.f = i2;
        return i2;
    }

    @Override // mf9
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        CharSequence charSequence;
        long j;
        p3a p3aVar = this.e;
        ArrayList arrayList = p3aVar.d;
        ArrayList arrayList2 = p3aVar.e;
        int i2 = ig9Var.f;
        View view = ig9Var.a;
        CharSequence charSequence2 = null;
        if (i2 == 0) {
            ((li5) view).setText(kh6.M0(2131749290, null));
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                view.requestLayout();
                return;
            }
            return;
        }
        ni5 ni5Var = (ni5) view;
        int size = this.c.size();
        int size2 = arrayList2.size();
        int size3 = arrayList.size();
        int i3 = i - 1;
        TLObject tLObject = (i3 < 0 || i3 >= size) ? (i3 < size || i3 >= size3 + size) ? (i3 <= size + size3 || i3 > (size2 + size) + size3) ? null : (TLObject) arrayList2.get(((i3 - size) - size3) - 1) : (TLObject) arrayList.get(i3 - size) : (TLObject) this.c.get(i3);
        if (tLObject != null) {
            String K = tLObject instanceof TLRPC.User ? ((TLRPC.User) tLObject).username : we2.K((TLRPC.Chat) tLObject, false);
            if (i3 < size) {
                charSequence = (CharSequence) this.d.get(i3);
                if (charSequence != null && !TextUtils.isEmpty(K)) {
                }
                charSequence2 = charSequence;
                charSequence = null;
            } else if (i3 > size && !TextUtils.isEmpty(K)) {
                String str = p3aVar.c;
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
                        spannableStringBuilder.setSpan(new rr4(nwb.q6, null), B1, length + B1, 33);
                    }
                    charSequence = spannableStringBuilder;
                } catch (Exception unused) {
                    charSequence = K;
                }
            }
            Object object = ni5Var.getObject();
            long j2 = !(object instanceof TLRPC.User) ? ((TLRPC.User) object).id : object instanceof TLRPC.Chat ? -((TLRPC.Chat) object).id : 0L;
            ni5Var.d(tLObject, charSequence2, charSequence);
            j = !(tLObject instanceof TLRPC.User) ? ((TLRPC.User) tLObject).id : tLObject instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject).id : 0L;
            if (j == 0) {
                az5 az5Var = this.n;
                wn6 wn6Var = az5Var.J1;
                if (wn6Var == null || wn6Var.h(j) < 0) {
                    ni5Var.c(az5Var.V1.h(j) >= 0, j2 == j);
                    ni5Var.setCheckBoxEnabled(true);
                    return;
                } else {
                    ni5Var.c(true, j2 == j);
                    ni5Var.setCheckBoxEnabled(false);
                    return;
                }
            }
            return;
        }
        charSequence = null;
        Object object2 = ni5Var.getObject();
        if (!(object2 instanceof TLRPC.User)) {
        }
        ni5Var.d(tLObject, charSequence2, charSequence);
        if (!(tLObject instanceof TLRPC.User)) {
        }
        if (j == 0) {
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        if (i == 1) {
            view = new ni5(context, 1, 0, false);
        } else if (i == 2) {
            view = new wb((byte) 18, context, this);
        } else if (i != 4) {
            li5 li5Var = new li5(context);
            lxb.h(nwb.e7, null, li5Var);
            Drawable drawable = li5Var.getResources().getDrawable(R.drawable.shadowdown);
            li5Var.a = drawable;
            lxb.x(li5Var, drawable, nwb.Oi, null, PorterDuff.Mode.MULTIPLY);
            TextView textView = new TextView(li5Var.getContext());
            li5Var.b = textView;
            lu2.s(textView, 1, 14.0f);
            lxb.X(textView, nwb.Pi, null);
            textView.setGravity((kh6.a0 ? 5 : 3) | 16);
            li5Var.addView(textView, k1f.d(-1, -1.0f, (kh6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
            view = li5Var;
        } else {
            view = new View(context);
        }
        return new re9(view);
    }
}
