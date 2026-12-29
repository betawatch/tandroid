// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class va1 extends u6f {
    public static final /* synthetic */ int b = 0;

    static {
        u6f.h(new va1());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        byte b2;
        boolean z2;
        SpannableString spannableString;
        int i;
        boolean z3;
        ?? r12;
        int i2;
        xa1 xa1Var = (xa1) v6fVar.H;
        wa1 wa1Var = (wa1) view;
        View.OnClickListener onClickListener = v6fVar.E;
        int i3 = wa1Var.a;
        ie0 ie0Var = wa1Var.b;
        l59 l59Var = wa1Var.d;
        ImageView imageView = wa1Var.c;
        boolean z4 = xa1Var.e;
        ArrayList arrayList = xa1Var.c;
        ArrayList arrayList2 = xa1Var.b;
        imageView.setImageResource(z4 ? R.drawable.menu_videocall : R.drawable.menu_call_create_2_24);
        TLRPC.Message message = (TLRPC.Message) arrayList.get(0);
        String str = fj6.a0 ? "\u202b" : "";
        if (arrayList.size() == 1) {
            StringBuilder l = h50.l(str, "  ");
            b2 = 1;
            l.append(fj6.t(message.date));
            spannableString = new SpannableString(l.toString());
            z2 = false;
        } else {
            b2 = 1;
            z2 = false;
            spannableString = new SpannableString(String.format(str.concat("  (%d) %s"), Integer.valueOf(arrayList.size()), fj6.t(message.date)));
        }
        byte b3 = xa1Var.d;
        Object obj = null;
        if (b3 != 0) {
            if (b3 == b2) {
                if (wa1Var.h == null) {
                    Drawable mutate = wa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                    i2 = 0;
                    mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
                    ane.x(l59Var, mutate, yle.u6, null, PorterDuff.Mode.MULTIPLY);
                    wa1Var.h = mutate;
                } else {
                    i2 = 0;
                }
                spannableString.setSpan(new ImageSpan(wa1Var.h, i2), str.length(), str.length() + 1, 33);
            } else if (b3 == 2) {
                Drawable mutate2 = wa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_in_16).mutate();
                mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
                mutate2.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.l7, false), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate2, 0), str.length(), str.length() + 1, 33);
            } else if (b3 == 3) {
                Drawable mutate3 = wa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                boolean z5 = z2;
                mutate3.setBounds(z5 ? 1 : 0, z5 ? 1 : 0, mutate3.getIntrinsicWidth(), mutate3.getIntrinsicHeight());
                mutate3.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.l7, z5), PorterDuff.Mode.MULTIPLY));
                spannableString.setSpan(new ImageSpan(mutate3, z5 ? 1 : 0), str.length(), str.length() + 1, 33);
            }
            obj = null;
        } else {
            if (wa1Var.f == null) {
                Drawable mutate4 = wa1Var.getContext().getResources().getDrawable(R.drawable.mini_call_out_16).mutate();
                i = 0;
                mutate4.setBounds(0, 0, mutate4.getIntrinsicWidth(), mutate4.getIntrinsicHeight());
                obj = null;
                ane.x(l59Var, mutate4, yle.u6, null, PorterDuff.Mode.MULTIPLY);
                wa1Var.f = mutate4;
            } else {
                i = 0;
                obj = null;
            }
            spannableString.setSpan(new ImageSpan(wa1Var.f, i), str.length(), str.length() + 1, 33);
        }
        if (xa1Var.a != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i4 = 0; i4 < Math.min(3, arrayList2.size()); i4++) {
                if (i4 > 0) {
                    sb.append(", ");
                }
                sb.append(gj3.t((TLObject) arrayList2.get(i4)));
            }
            if (arrayList2.size() > 3) {
                sb.append(" ");
                r12 = 0;
                sb.append(fj6.G(arrayList2.size() - 3, "AndOther", new Object[0]));
            } else {
                r12 = 0;
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            arrayList3.add(t9f.h(i3).f());
            l59Var.setAllowEmojiStatus(r12);
            l59 l59Var2 = wa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(r12);
            }
            l59Var2.w(obj, null, sb.toString(), spannableString, false, false);
            ie0Var.setVisibility(r12);
            l59Var.n.f();
            l59Var.e = true;
            int min = Math.min(3, arrayList3.size());
            for (int i5 = 0; i5 < min; i5++) {
                ie0Var.b(i5, i3, (TLObject) arrayList3.get(i5));
            }
            z3 = false;
            ie0Var.a(false);
        } else {
            SpannableString spannableString2 = spannableString;
            z3 = false;
            l59Var.setAllowEmojiStatus(true);
            l59 l59Var3 = wa1Var.d;
            if (!arrayList2.isEmpty()) {
                obj = arrayList2.get(0);
            }
            l59Var3.w(obj, null, null, spannableString2, false, false);
            ie0Var.setVisibility(8);
            l59Var.e = false;
        }
        imageView.setTag(xa1Var);
        imageView.setOnClickListener(onClickListener);
        boolean z6 = v6fVar.e;
        ki2 ki2Var = wa1Var.e;
        if (ki2Var == null) {
            return;
        }
        ki2Var.a(z6, z3);
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new wa1(context, i);
    }
}
