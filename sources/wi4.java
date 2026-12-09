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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wi4 extends oa {
    public final Context d;
    public final /* synthetic */ zi4 e;

    public wi4(zi4 zi4Var, Context context) {
        this.e = zi4Var;
        this.d = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return (i == 3 || i == 0 || i == 2 || i == 5 || i == 9 || i == 11) ? false : true;
    }

    @Override // mf9
    public final int b() {
        return this.e.Q.size();
    }

    @Override // mf9
    public final int d(int i) {
        qi4 qi4Var = (qi4) this.e.Q.get(i);
        if (qi4Var == null) {
            return 3;
        }
        return qi4Var.a;
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        String M0;
        int i2;
        zi4 zi4Var = this.e;
        ArrayList arrayList = zi4Var.Q;
        qi4 qi4Var = (qi4) arrayList.get(i);
        if (qi4Var != null) {
            int i3 = i + 1;
            boolean z = false;
            boolean z2 = (i3 >= arrayList.size() || (i2 = ((qi4) arrayList.get(i3)).a) == 3 || i2 == 6) ? false : true;
            int i4 = ig9Var.f;
            View view = ig9Var.a;
            if (i4 == 0) {
                zk5 zk5Var = (zk5) view;
                boolean z3 = qi4Var.f;
                String str = qi4Var.d;
                if (z3) {
                    zk5Var.setText(zi4.E0(0, str, false));
                    return;
                } else {
                    zk5Var.setText(str);
                    return;
                }
            }
            if (i4 == 1) {
                kjc kjcVar = (kjc) view;
                String str2 = qi4Var.i;
                if (str2 != null) {
                    kjcVar.d(str2, qi4Var.d, null, z2);
                    return;
                }
                long j = qi4Var.h;
                if (j > 0) {
                    TLRPC.User X1 = zi4Var.getMessagesController().X1(Long.valueOf(j));
                    if (X1 != null) {
                        kjcVar.d(X1, null, X1.bot ? kh6.M0(2131753142, null) : X1.contact ? kh6.M0(2131750750, null) : kh6.M0(2131750677, null), z2);
                        return;
                    }
                    return;
                }
                TLRPC.Chat M02 = zi4Var.getMessagesController().M0(Long.valueOf(-j));
                if (M02 != null) {
                    if (we2.Y(M02)) {
                        M0 = kh6.M0(2131751948, null);
                    } else if (M02.participants_count != 0) {
                        boolean V = we2.V(M02);
                        int i5 = M02.participants_count;
                        M0 = V ? kh6.H(',', "Subscribers", i5) : kh6.H(',', "Members", i5);
                    } else {
                        M0 = !we2.t0(M02) ? (!we2.T(M02) || M02.megagroup) ? kh6.M0(2131748376, null) : kh6.M0(2131752292, null) : (!we2.T(M02) || M02.megagroup) ? kh6.M0(2131748373, null) : kh6.M0(2131752281, null);
                    }
                    kjcVar.d(M02, null, M0, z2);
                    return;
                }
                return;
            }
            if (i4 != 4) {
                switch (i4) {
                    case 6:
                        ((wtb) view).setText(qi4Var.d);
                        break;
                    case 7:
                        ((ti4) view).e(qi4Var.m, z2);
                        break;
                    case 8:
                        hi4 hi4Var = (hi4) view;
                        if (hi4Var.c != z2) {
                            hi4Var.c = z2;
                            hi4Var.setWillNotDraw(!z2);
                            break;
                        }
                        break;
                    case 9:
                        oi4 oi4Var = (oi4) view;
                        zi4Var.J = oi4Var;
                        oi4Var.e(bn.cloneSpans(zi4Var.x, -1, oi4Var.s.getPaint().getFontMetricsInt(), 0.5f), false);
                        zi4Var.J.d(zi4Var.getUserConfig().p() ? zi4Var.F : -1, false);
                        zi4Var.J.setText(kh6.M0(2131750575, null));
                        break;
                    case 10:
                        xb8 xb8Var = (xb8) view;
                        xb8Var.setCloseAsLock(!zi4Var.getUserConfig().p());
                        xb8Var.a(zi4Var.getUserConfig().p() ? zi4Var.F : -1, false);
                        xb8Var.setOnColorClick(new xx1(this, xb8Var, (byte) 22));
                        break;
                    case 11:
                        pi4 pi4Var = (pi4) view;
                        zi4Var.K = pi4Var;
                        pi4Var.setText(qi4Var.d);
                        mj mjVar = pi4Var.r;
                        mjVar.setText(qi4Var.e);
                        mjVar.setOnClickListener(qi4Var.c);
                        break;
                }
                return;
            }
            fi4 fi4Var = (fi4) view;
            boolean z4 = qi4Var.l;
            ImageView imageView = fi4Var.a;
            TextView textView = fi4Var.b;
            lxb.s(imageView, z4 ? nwb.q7 : nwb.o6, null, PorterDuff.Mode.MULTIPLY);
            lxb.X(textView, z4 ? nwb.p7 : nwb.q6, null);
            int i6 = qi4Var.k;
            String str3 = qi4Var.d;
            ImageView imageView2 = fi4Var.a;
            int i7 = kh6.a0 ? -1 : 1;
            if (i6 == 0) {
                imageView2.setVisibility(8);
            } else {
                imageView2.setVisibility(0);
                imageView2.setImageResource(i6);
            }
            if (kh6.a0) {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            } else {
                ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).leftMargin = bm.M(i6 == 0 ? 24.0f : 72.0f);
            }
            textView.setText(str3);
            if (!z2 && i6 != 0) {
                z = true;
            }
            Boolean bool = fi4Var.e;
            if (bool == null || bool.booleanValue() != z) {
                fi4Var.e = Boolean.valueOf(z);
                if (fi4Var.c == i6) {
                    textView.clearAnimation();
                    textView.animate().translationX(z ? bm.M(i7 * (-7)) : 0.0f).setDuration(180L).setInterpolator(t63.h).start();
                } else {
                    textView.setTranslationX(z ? bm.M(i7 * (-7)) : 0.0f);
                }
            }
            fi4Var.d = z2;
            fi4Var.setWillNotDraw(!z2);
            fi4Var.c = i6;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        iwb iwbVar;
        int i2;
        View view;
        int i3;
        View view2;
        int i4;
        int i5;
        iwb iwbVar2;
        iwb iwbVar3;
        Context context = this.d;
        zi4 zi4Var = this.e;
        switch (i) {
            case 0:
                view2 = new zk5(context, 22);
                view = view2;
                break;
            case 1:
                kjc kjcVar = new kjc(context, 6, 0, false);
                kjcVar.setSelfAsSavedMessages(true);
                view = kjcVar;
                break;
            case 2:
                hva hvaVar = (hva) zi4Var.fragmentView;
                String M0 = kh6.M0(2131750690, null);
                iwbVar = ((e) zi4Var).resourceProvider;
                ui4 ui4Var = new ui4(this.d, hvaVar, M0, false, 12, iwbVar);
                zi4Var.L = ui4Var;
                ui4Var.r = false;
                ui4Var.s = true;
                xv3 xv3Var = ui4Var.b;
                xv3Var.getEditText().setEmojiColor(Integer.valueOf(zi4Var.getThemedColor(nwb.Di)));
                xv3Var.setEmojiViewCacheType(25);
                xv3Var.setText(zi4Var.x);
                i2 = ((e) zi4Var).currentAccount;
                qm.r(i2, zi4Var.y);
                jw3 editText = xv3Var.getEditText();
                editText.addTextChangedListener(new aj());
                editText.addTextChangedListener(new d7(this, (byte) 23));
                editText.setPadding(bm.M(7.0f), editText.getPaddingTop(), editText.getPaddingRight(), editText.getPaddingBottom());
                xv3Var.getEditText().setImeOptions(268435462);
                view = ui4Var;
                break;
            case 3:
                view = new ska(context, (op9) null);
                break;
            case 4:
                fi4 fi4Var = new fi4(context);
                fi4Var.d = true;
                fi4Var.e = null;
                ImageView imageView = new ImageView(context);
                fi4Var.a = imageView;
                imageView.setScaleType(ImageView.ScaleType.CENTER);
                fi4Var.addView(imageView, k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 16, 24.0f, 0.0f, 24.0f, 0.0f));
                TextView textView = new TextView(context);
                fi4Var.b = textView;
                textView.setTextSize(1, 16.0f);
                textView.setLines(1);
                textView.setSingleLine();
                int i6 = 24;
                if (kh6.a0) {
                    i3 = 24;
                    i6 = 0;
                } else {
                    i3 = 0;
                }
                textView.setPadding(i3, 0, i6, 0);
                textView.setGravity(kh6.a0 ? 5 : 3);
                boolean z = kh6.a0;
                fi4Var.addView(textView, k1f.d(-1, -2.0f, 23, z ? 0.0f : 72.0f, 0.0f, z ? 72.0f : 0.0f, 0.0f));
                view = fi4Var;
                break;
            case 5:
                kd kdVar = new kd(context, (byte) 22);
                la9 la9Var = new la9(context);
                kdVar.b = la9Var;
                la9Var.f(R.raw.filter_new, 100, 100, null);
                la9Var.setScaleType(ImageView.ScaleType.CENTER);
                la9Var.d();
                kdVar.addView(la9Var, k1f.d(100, 100.0f, 17, 0.0f, 0.0f, 0.0f, 0.0f));
                la9Var.setOnClickListener(new kh3(kdVar, (byte) 14));
                view2 = kdVar;
                view = view2;
                break;
            case 6:
            default:
                view = new wtb(context);
                break;
            case 7:
                i4 = ((e) zi4Var).currentAccount;
                view = new vi4(this, this.d, zi4Var, i4, zi4Var.r.a);
                break;
            case 8:
                view = new hi4(context);
                break;
            case 9:
                view = new oi4(zi4Var, context);
                break;
            case 10:
                Activity parentActivity = zi4Var.getParentActivity();
                i5 = ((e) zi4Var).currentAccount;
                iwbVar2 = ((e) zi4Var).resourceProvider;
                view = new xb8(2, i5, iwbVar2, parentActivity);
                break;
            case 11:
                iwbVar3 = ((e) zi4Var).resourceProvider;
                view = new pi4(context, iwbVar3);
                break;
        }
        return new re9(view);
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i == 2 || i != 9) {
            return;
        }
        oi4 oi4Var = (oi4) ig9Var.a;
        zi4 zi4Var = this.e;
        oi4Var.e(bn.cloneSpans(zi4Var.x, -1, zi4Var.J.s.getPaint().getFontMetricsInt(), 0.5f), true);
    }

    @Override // mf9
    public final void z(ig9 ig9Var) {
        if (ig9Var.f == 2) {
            aw3 aw3Var = (aw3) ig9Var.a;
            aw3Var.b.m(true);
            aw3Var.b.l();
        }
    }
}
