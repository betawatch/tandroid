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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wn4 extends oa {
    public final Context d;
    public final /* synthetic */ zn4 e;

    public wn4(zn4 zn4Var, Context context) {
        this.e = zn4Var;
        this.d = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // to9
    public final int b() {
        return this.e.T.size();
    }

    @Override // to9
    public final int d(int i) {
        rn4 rn4Var = (rn4) this.e.T.get(i);
        if (rn4Var == null) {
            return 3;
        }
        return rn4Var.a;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        String M0;
        int i2;
        zn4 zn4Var = this.e;
        ArrayList arrayList = zn4Var.T;
        rn4 rn4Var = (rn4) arrayList.get(i);
        if (rn4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((rn4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = pp9Var.f;
            View view = pp9Var.a;
            if (i4 == 0) {
                or5 or5Var = (or5) view;
                boolean z3 = rn4Var.f;
                String str = rn4Var.d;
                if (z3) {
                    or5Var.setText(zn4.M0(0, str, false));
                    return;
                } else {
                    or5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                jfe jfeVar = (jfe) view;
                String str2 = rn4Var.i;
                if (str2 != null) {
                    jfeVar.d(str2, rn4Var.d, null, z2);
                    return;
                }
                long j = rn4Var.h;
                if (j > 0) {
                    TLRPC.User b2 = zn4Var.getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        jfeVar.d(b2, null, b2.bot ? qo6.M0(2131753111, null) : b2.contact ? qo6.M0(2131750715, null) : qo6.M0(2131750642, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = zn4Var.getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    if (yg2.Y(O0)) {
                        M0 = qo6.M0(2131751913, null);
                    } else if (O0.participants_count != 0) {
                        boolean V = yg2.V(O0);
                        int i5 = O0.participants_count;
                        M0 = V ? qo6.H(',', "Subscribers", i5) : qo6.H(',', "Members", i5);
                    } else {
                        M0 = !yg2.t0(O0) ? (!yg2.T(O0) || O0.megagroup) ? qo6.M0(2131748280, null) : qo6.M0(2131752258, null) : (!yg2.T(O0) || O0.megagroup) ? qo6.M0(2131748277, null) : qo6.M0(2131752247, null);
                    }
                    jfeVar.d(O0, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((xod) view).setText(rn4Var.d);
                        break;
                    case 7:
                        ((tn4) view).e(rn4Var.m, z2);
                        break;
                    case 8:
                        in4 in4Var = (in4) view;
                        if (in4Var.c != z2) {
                            in4Var.c = z2;
                            in4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        pn4 pn4Var = (pn4) view;
                        zn4Var.M = pn4Var;
                        pn4Var.e(ao.cloneSpans(zn4Var.x, -1, pn4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        zn4Var.M.d(zn4Var.getUserConfig().p() ? zn4Var.I : -1, false);
                        zn4Var.M.setText(qo6.M0(2131750540, null));
                        break;
                    case 10:
                        uk8 uk8Var = (uk8) view;
                        uk8Var.setCloseAsLock(!zn4Var.getUserConfig().p());
                        uk8Var.a(zn4Var.getUserConfig().p() ? zn4Var.I : -1, false);
                        uk8Var.setOnColorClick(new pw1(this, uk8Var, (byte) 24));
                        break;
                    case 11:
                        qn4 qn4Var = (qn4) view;
                        zn4Var.N = qn4Var;
                        qn4Var.setText(rn4Var.d);
                        mk mkVar = qn4Var.r;
                        mkVar.setText(rn4Var.e);
                        mkVar.setOnClickListener(rn4Var.c);
                        break;
                }
                return;
            }
            gn4 gn4Var = (gn4) view;
            boolean z4 = rn4Var.l;
            ImageView imageView = gn4Var.a;
            TextView textView = gn4Var.b;
            qsd.s(imageView, z4 ? ord.k7 : ord.i6, null, PorterDuff.Mode.MULTIPLY);
            qsd.X(textView, z4 ? ord.j7 : ord.k6, null);
            int i6 = rn4Var.k;
            String str3 = rn4Var.d;
            ImageView imageView2 = gn4Var.a;
            int i7 = qo6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (qo6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = an.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = an.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = gn4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                gn4Var.e = Boolean.valueOf(z);
                if (gn4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? an.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(d93.h).start();
                } else {
                    textView.setTranslationX(z ? an.M(i7 * (-7)) : 0.0f);
                }
            }
            gn4Var.d = z2;
            gn4Var.setWillNotDraw(!z2);
            gn4Var.c = i6;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        krd krdVar2;
        krd krdVar3;
        Context context = this.d;
        zn4 zn4Var = this.e;
        switch (i) {
            case 0:
                view2 = new or5(context, 22);
                view = view2;
                break;
            case 1:
                jfe jfeVar = new jfe(context, 6, 0, false);
                jfeVar.setSelfAsSavedMessages(true);
                view = jfeVar;
                break;
            case 2:
                b6b b6bVar = (b6b) zn4Var.fragmentView;
                String M0 = qo6.M0(2131750655, null);
                krdVar = ((e) zn4Var).resourceProvider;
                un4 un4Var = new un4(this.d, b6bVar, M0, false, 12, krdVar);
                zn4Var.O = un4Var;
                un4Var.r = false;
                un4Var.s = true;
                b04 b04Var = un4Var.b;
                b04Var.getEditText().setEmojiColor(Integer.valueOf(zn4Var.getThemedColor(ord.xi)));
                b04Var.setEmojiViewCacheType(25);
                b04Var.setText(zn4Var.x);
                i2 = ((e) zn4Var).currentAccount;
                pn.r(i2, zn4Var.y);
                o04 editText = b04Var.getEditText();
                editText.addTextChangedListener(new ak());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(an.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                b04Var.getEditText().setImeOptions(268435462);
                view = un4Var;
                break;
            case 3:
                view = new iva(context, (de9) null);
                break;
            case 4:
                gn4 gn4Var = new gn4(context);
                gn4Var.d = true;
                gn4Var.e = null;
                ImageView imageView = new ImageView(context);
                gn4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                gn4Var.addView(imageView, tzg.d(24, 24.0f, (qo6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                gn4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (qo6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(qo6.a0 ? 5 : 3);
                boolean z = qo6.a0;
                gn4Var.addView(textView, tzg.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = gn4Var;
                break;
            case 5:
                me meVar = new me(context, (byte) 22);
                tj9 tj9Var = new tj9(context);
                meVar.b = tj9Var;
                tj9Var.f(R.raw.filter_new, 100, 100, null);
                tj9Var.setScaleType(ImageView.ScaleType.CENTER);
                tj9Var.d();
                meVar.addView(tj9Var, tzg.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                tj9Var.setOnClickListener(new pk3(meVar, (byte) 15));
                view2 = meVar;
                view = view2;
                break;
            case 6:
            default:
                view = new xod(context);
                break;
            case 7:
                i4 = ((e) zn4Var).currentAccount;
                view = new vn4(this, this.d, zn4Var, i4, zn4Var.r.a);
                break;
            case 8:
                view = new in4(context);
                break;
            case 9:
                view = new pn4(zn4Var, context);
                break;
            case 10:
                Activity parentActivity = zn4Var.getParentActivity();
                i5 = ((e) zn4Var).currentAccount;
                krdVar2 = ((e) zn4Var).resourceProvider;
                view = new uk8(2, i5, krdVar2, parentActivity);
                break;
            case 11:
                krdVar3 = ((e) zn4Var).resourceProvider;
                view = new qn4(context, krdVar3);
                break;
        }
        return new yn9(view);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        pn4 pn4Var = (pn4) pp9Var.a;
        zn4 zn4Var = this.e;
        pn4Var.e(ao.cloneSpans(zn4Var.x, -1, zn4Var.M.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // to9
    public final void z(pp9 pp9Var) {
        if (pp9Var.f == 2) {
            e04 e04Var = (e04) pp9Var.a;
            e04Var.b.m(true);
            e04Var.b.l();
        }
    }
}
