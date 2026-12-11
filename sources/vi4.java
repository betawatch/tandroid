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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vi4 extends na {
    public final Context d;
    public final /* synthetic */ yi4 e;

    public vi4(yi4 yi4Var, Context context) {
        this.e = yi4Var;
        this.d = context;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int i = zf9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // df9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // df9
    public final int d(int i) {
        oi4 oi4Var = (oi4) this.e.Q.get(i);
        if (oi4Var == null) {
            return 3;
        }
        return oi4Var.a;
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        String M0;
        int i2;
        yi4 yi4Var = this.e;
        ArrayList arrayList = yi4Var.Q;
        oi4 oi4Var = (oi4) arrayList.get(i);
        if (oi4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((oi4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = zf9Var.f;
            View view = zf9Var.a;
            if (i4 == 0) {
                yk5 yk5Var = (yk5) view;
                boolean z3 = oi4Var.f;
                String str = oi4Var.d;
                if (z3) {
                    yk5Var.setText(yi4.F0(0, str, false));
                    return;
                } else {
                    yk5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                ajc ajcVar = (ajc) view;
                String str2 = oi4Var.i;
                if (str2 != null) {
                    ajcVar.d(str2, oi4Var.d, null, z2);
                    return;
                }
                long j = oi4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = yi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        ajcVar.d(X1, null, X1.bot ? jh6.M0(2131753143, null) : X1.contact ? jh6.M0(2131750751, null) : jh6.M0(2131750678, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = yi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (ve2.Y(M02)) {
                        M0 = jh6.M0(2131751949, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = ve2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? jh6.H(',', "Subscribers", i5) : jh6.H(',', "Members", i5);
                    } else {
                        M0 = !ve2.t0(M02) ? (!ve2.T(M02) || M02.megagroup) ? jh6.M0(2131748368, null) : jh6.M0(2131752293, null) : (!ve2.T(M02) || M02.megagroup) ? jh6.M0(2131748365, null) : jh6.M0(2131752282, null);
                    }
                    ajcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((rtb) view).setText(oi4Var.d);
                        break;
                    case 7:
                        ((si4) view).e(oi4Var.m, z2);
                        break;
                    case 8:
                        gi4 gi4Var = (gi4) view;
                        if (gi4Var.c != z2) {
                            gi4Var.c = z2;
                            gi4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        mi4 mi4Var = (mi4) view;
                        yi4Var.J = mi4Var;
                        mi4Var.e(an.cloneSpans(yi4Var.x, -1, mi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        yi4Var.J.d(yi4Var.getUserConfig().p() ? yi4Var.F : -1, false);
                        yi4Var.J.setText(jh6.M0(2131750576, null));
                        break;
                    case 10:
                        ob8 ob8Var = (ob8) view;
                        ob8Var.setCloseAsLock(!yi4Var.getUserConfig().p());
                        ob8Var.a(yi4Var.getUserConfig().p() ? yi4Var.F : -1, false);
                        ob8Var.setOnColorClick(new tx1(this, ob8Var, (byte) 22));
                        break;
                    case 11:
                        ni4 ni4Var = (ni4) view;
                        yi4Var.K = ni4Var;
                        ni4Var.setText(oi4Var.d);
                        lj ljVar = ni4Var.r;
                        ljVar.setText(oi4Var.e);
                        ljVar.setOnClickListener(oi4Var.c);
                        break;
                }
                return;
            }
            ei4 ei4Var = (ei4) view;
            boolean z4 = oi4Var.l;
            ImageView imageView = ei4Var.a;
            TextView textView = ei4Var.b;
            hxb.s(imageView, z4 ? jwb.q7 : jwb.o6, null, PorterDuff.Mode.MULTIPLY);
            hxb.X(textView, z4 ? jwb.p7 : jwb.q6, null);
            int i6 = oi4Var.k;
            String str3 = oi4Var.d;
            ImageView imageView2 = ei4Var.a;
            int i7 = jh6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (jh6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = am.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = am.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = ei4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                ei4Var.e = Boolean.valueOf(z);
                if (ei4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? am.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(r63.h).start();
                } else {
                    textView.setTranslationX(z ? am.M(i7 * (-7)) : 0.0f);
                }
            }
            ei4Var.d = z2;
            ei4Var.setWillNotDraw(!z2);
            ei4Var.c = i6;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        ewb ewbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        ewb ewbVar2;
        ewb ewbVar3;
        Context context = this.d;
        yi4 yi4Var = this.e;
        switch (i) {
            case 0:
                view2 = new yk5(context, 22);
                view = view2;
                break;
            case 1:
                ajc ajcVar = new ajc(context, 6, 0, false);
                ajcVar.setSelfAsSavedMessages(true);
                view = ajcVar;
                break;
            case 2:
                bva bvaVar = (bva) yi4Var.fragmentView;
                String M0 = jh6.M0(2131750691, null);
                ewbVar = ((e) yi4Var).resourceProvider;
                ti4 ti4Var = new ti4(this.d, bvaVar, M0, false, 12, ewbVar);
                yi4Var.L = ti4Var;
                ti4Var.r = false;
                ti4Var.s = true;
                vv3 vv3Var = ti4Var.b;
                vv3Var.getEditText().setEmojiColor(Integer.valueOf(yi4Var.getThemedColor(jwb.Di)));
                vv3Var.setEmojiViewCacheType(25);
                vv3Var.setText(yi4Var.x);
                i2 = ((e) yi4Var).currentAccount;
                pm.r(i2, yi4Var.y);
                hw3 editText = vv3Var.getEditText();
                editText.addTextChangedListener(new zi());
                editText.addTextChangedListener(new d7(this, (byte) 22));
                editText.setPadding(am.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                vv3Var.getEditText().setImeOptions(268435462);
                view = ti4Var;
                break;
            case 3:
                view = new mka(context, (gp9) null);
                break;
            case 4:
                ei4 ei4Var = new ei4(context);
                ei4Var.d = true;
                ei4Var.e = null;
                ImageView imageView = new ImageView(context);
                ei4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                ei4Var.addView(imageView, b1f.d(24, 24.0f, (jh6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                ei4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (jh6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(jh6.a0 ? 5 : 3);
                boolean z = jh6.a0;
                ei4Var.addView(textView, b1f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = ei4Var;
                break;
            case 5:
                jd jdVar = new jd(context, (byte) 22);
                ca9 ca9Var = new ca9(context);
                jdVar.b = ca9Var;
                ca9Var.f(R.raw.filter_new, 100, 100, null);
                ca9Var.setScaleType(ImageView.ScaleType.CENTER);
                ca9Var.d();
                jdVar.addView(ca9Var, b1f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                ca9Var.setOnClickListener(new jh3(jdVar, (byte) 14));
                view2 = jdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new rtb(context);
                break;
            case 7:
                i4 = ((e) yi4Var).currentAccount;
                view = new ui4(this, this.d, yi4Var, i4, yi4Var.r.a);
                break;
            case 8:
                view = new gi4(context);
                break;
            case 9:
                view = new mi4(yi4Var, context);
                break;
            case 10:
                Activity parentActivity = yi4Var.getParentActivity();
                i5 = ((e) yi4Var).currentAccount;
                ewbVar2 = ((e) yi4Var).resourceProvider;
                view = new ob8(2, i5, ewbVar2, parentActivity);
                break;
            case 11:
                ewbVar3 = ((e) yi4Var).resourceProvider;
                view = new ni4(context, ewbVar3);
                break;
        }
        return new ie9(view);
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        int i = zf9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        mi4 mi4Var = (mi4) zf9Var.a;
        yi4 yi4Var = this.e;
        mi4Var.e(an.cloneSpans(yi4Var.x, -1, yi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // df9
    public final void z(zf9 zf9Var) {
        if (zf9Var.f == 2) {
            yv3 yv3Var = (yv3) zf9Var.a;
            yv3Var.b.m(true);
            yv3Var.b.l();
        }
    }
}
