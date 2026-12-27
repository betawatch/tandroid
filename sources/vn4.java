// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vn4 extends oa {
    public final Context d;
    public final /* synthetic */ yn4 e;

    public vn4(yn4 yn4Var, Context context) {
        this.e = yn4Var;
        this.d = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // un9
    public final int b() {
        return this.e.T.size();
    }

    @Override // un9
    public final int d(int i) {
        qn4 qn4Var = (qn4) this.e.T.get(i);
        if (qn4Var == null) {
            return 3;
        }
        return qn4Var.a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        String M0;
        int i2;
        yn4 yn4Var = this.e;
        ArrayList arrayList = yn4Var.T;
        qn4 qn4Var = (qn4) arrayList.get(i);
        if (qn4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((qn4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = qo9Var.f;
            View view = qo9Var.a;
            if (i4 == 0) {
                mr5 mr5Var = (mr5) view;
                boolean z3 = qn4Var.f;
                String str = qn4Var.d;
                if (z3) {
                    mr5Var.setText(yn4.M0(0, str, false));
                    return;
                } else {
                    mr5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                xde xdeVar = (xde) view;
                String str2 = qn4Var.i;
                if (str2 != null) {
                    xdeVar.d(str2, qn4Var.d, null, z2);
                    return;
                }
                long j = qn4Var.h;
                if (j > 0) {
                    TLRPC.User b2 = yn4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        xdeVar.d(b2, null, b2.bot ? oo6.M0(2131753111, null) : b2.contact ? oo6.M0(2131750715, null) : oo6.M0(2131750642, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = yn4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (xg2.Y(O0)) {
                        M0 = oo6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = xg2.V(O0);
                        int i5 = O0.participants_count;
                        M0 = V ? oo6.H(',', "Subscribers", i5) : oo6.H(',', "Members", i5);
                    } else {
                        M0 = !xg2.t0(O0) ? (!xg2.T(O0) || O0.megagroup) ? oo6.M0(2131748280, null) : oo6.M0(2131752258, null) : (!xg2.T(O0) || O0.megagroup) ? oo6.M0(2131748277, null) : oo6.M0(2131752247, null);
                    }
                    xdeVar.d(O0, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((ond) view).setText(qn4Var.d);
                        break;
                    case 7:
                        ((sn4) view).e(qn4Var.m, z2);
                        break;
                    case 8:
                        hn4 hn4Var = (hn4) view;
                        if (hn4Var.c != z2) {
                            hn4Var.c = z2;
                            hn4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        on4 on4Var = (on4) view;
                        yn4Var.M = on4Var;
                        on4Var.e(ao.cloneSpans(yn4Var.x, -1, on4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        yn4Var.M.d(yn4Var.getUserConfig().p() ? yn4Var.I : -1, false);
                        yn4Var.M.setText(oo6.M0(2131750540, null));
                        break;
                    case 10:
                        tj8 tj8Var = (tj8) view;
                        tj8Var.setCloseAsLock(!yn4Var.getUserConfig().p());
                        tj8Var.a(yn4Var.getUserConfig().p() ? yn4Var.I : -1, false);
                        tj8Var.setOnColorClick(new ow1(this, tj8Var, (byte) 24));
                        break;
                    case 11:
                        pn4 pn4Var = (pn4) view;
                        yn4Var.N = pn4Var;
                        pn4Var.setText(qn4Var.d);
                        mk mkVar = pn4Var.r;
                        mkVar.setText(qn4Var.e);
                        mkVar.setOnClickListener(qn4Var.c);
                        break;
                }
                return;
            }
            fn4 fn4Var = (fn4) view;
            boolean z4 = qn4Var.l;
            ImageView imageView = fn4Var.a;
            TextView textView = fn4Var.b;
            hrd.s(imageView, z4 ? fqd.k7 : fqd.i6, null, PorterDuff.Mode.MULTIPLY);
            hrd.X(textView, z4 ? fqd.j7 : fqd.k6, null);
            int i6 = qn4Var.k;
            String str3 = qn4Var.d;
            ImageView imageView2 = fn4Var.a;
            int i7 = oo6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (oo6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = an.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = an.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = fn4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                fn4Var.e = Boolean.valueOf(z);
                if (fn4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? an.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(c93.h).start();
                } else {
                    textView.setTranslationX(z ? an.M(i7 * (-7)) : 0.0f);
                }
            }
            fn4Var.d = z2;
            fn4Var.setWillNotDraw(!z2);
            fn4Var.c = i6;
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        bqd bqdVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        bqd bqdVar2;
        bqd bqdVar3;
        Context context = this.d;
        yn4 yn4Var = this.e;
        switch (i) {
            case 0:
                view2 = new mr5(context, 22);
                view = view2;
                break;
            case 1:
                xde xdeVar = new xde(context, 6, 0, false);
                xdeVar.setSelfAsSavedMessages(true);
                view = xdeVar;
                break;
            case 2:
                c5b c5bVar = (c5b) yn4Var.fragmentView;
                String M0 = oo6.M0(2131750655, null);
                bqdVar = ((e) yn4Var).resourceProvider;
                tn4 tn4Var = new tn4(this.d, c5bVar, M0, false, 12, bqdVar);
                yn4Var.O = tn4Var;
                tn4Var.r = false;
                tn4Var.s = true;
                a04 a04Var = tn4Var.b;
                a04Var.getEditText().setEmojiColor(Integer.valueOf(yn4Var.getThemedColor(fqd.xi)));
                a04Var.setEmojiViewCacheType(25);
                a04Var.setText(yn4Var.x);
                i2 = ((e) yn4Var).currentAccount;
                pn.r(i2, yn4Var.y);
                n04 editText = a04Var.getEditText();
                editText.addTextChangedListener(new ak());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(an.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                a04Var.getEditText().setImeOptions(268435462);
                view = tn4Var;
                break;
            case 3:
                view = new iua(context, (dd9) null);
                break;
            case 4:
                fn4 fn4Var = new fn4(context);
                fn4Var.d = true;
                fn4Var.e = null;
                ImageView imageView = new ImageView(context);
                fn4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                fn4Var.addView(imageView, hyg.d(24, 24.0f, (oo6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                fn4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (oo6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(oo6.a0 ? 5 : 3);
                boolean z = oo6.a0;
                fn4Var.addView(textView, hyg.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = fn4Var;
                break;
            case 5:
                me meVar = new me(context, (byte) 22);
                ti9 ti9Var = new ti9(context);
                meVar.b = ti9Var;
                ti9Var.f(R.raw.filter_new, 100, 100, null);
                ti9Var.setScaleType(ImageView.ScaleType.CENTER);
                ti9Var.d();
                meVar.addView(ti9Var, hyg.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                ti9Var.setOnClickListener(new ok3(meVar, (byte) 15));
                view2 = meVar;
                view = view2;
                break;
            case 6:
            default:
                view = new ond(context);
                break;
            case 7:
                i4 = ((e) yn4Var).currentAccount;
                view = new un4(this, this.d, yn4Var, i4, yn4Var.r.a);
                break;
            case 8:
                view = new hn4(context);
                break;
            case 9:
                view = new on4(yn4Var, context);
                break;
            case 10:
                Activity parentActivity = yn4Var.getParentActivity();
                i5 = ((e) yn4Var).currentAccount;
                bqdVar2 = ((e) yn4Var).resourceProvider;
                view = new tj8(2, i5, bqdVar2, parentActivity);
                break;
            case 11:
                bqdVar3 = ((e) yn4Var).resourceProvider;
                view = new pn4(context, bqdVar3);
                break;
        }
        return new zm9(view);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        int i = qo9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        on4 on4Var = (on4) qo9Var.a;
        yn4 yn4Var = this.e;
        on4Var.e(ao.cloneSpans(yn4Var.x, -1, yn4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // un9
    public final void z(qo9 qo9Var) {
        if (qo9Var.f == 2) {
            d04 d04Var = (d04) qo9Var.a;
            d04Var.b.m(true);
            d04Var.b.l();
        }
    }
}
