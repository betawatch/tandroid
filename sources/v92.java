// default package

import android.app.Activity;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v92 extends LinearLayout {
    public final hvb a;
    public final TextView b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v92(Activity activity, View view, int i, hvb hvbVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = hvbVar;
        int M = pl.M(18.0f);
        Paint e = hvbVar != null ? hvbVar.e("paintChatActionBackground") : null;
        e = e == null ? lvb.T0("paintChatActionBackground") : e;
        int i4 = lvb.a;
        setBackground(new b1a(this, view, M, e));
        setPadding(pl.M(16.0f), pl.M(12.0f), pl.M(16.0f), pl.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            jwb.X(textView, lvb.Zc, hvbVar);
            textView.setGravity(1);
            textView.setMaxWidth(pl.M(210.0f));
            arrayList.add(textView);
            addView(textView, j0f.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            jwb.X(textView2, lvb.Zc, hvbVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(pl.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, j0f.r(-2, -2, 49));
        } else {
            x89 x89Var = new x89(activity);
            x89Var.setAutoRepeat(true);
            x89Var.f(R.raw.utyan_saved_messages, rt7.E1, rt7.E1, null);
            x89Var.d();
            addView(x89Var, j0f.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751092;
        } else {
            if (i != 1) {
                textView3.setText(ag6.M0(2131752140, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(pl.o());
                textView3.setGravity(1);
                jwb.X(textView3, lvb.Zc, hvbVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(pl.M(260.0f));
                addView(textView3, j0f.t(-2, -2, (i == 2 ? ag6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout l = tg4.l(activity, 0);
                    addView(l, j0f.t(-2, -2, ag6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i5 = lvb.Zc;
                    jwb.s(imageView, i5, hvbVar, PorterDuff.Mode.MULTIPLY);
                    if (i == 0) {
                        imageView.setImageResource(R.drawable.ic_lock_white);
                    } else if (i == 2) {
                        imageView.setImageResource(R.drawable.list_circle);
                    } else {
                        imageView.setImageResource(R.drawable.groups_overview_check);
                    }
                    this.d.add(imageView);
                    TextView textView4 = new TextView(activity);
                    textView4.setTextSize(1, 15.0f);
                    jwb.X(textView4, i5, hvbVar);
                    this.c.add(textView4);
                    textView4.setGravity((ag6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(pl.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(ag6.M0(2131751093, null));
                                    } else if (i == 2) {
                                        textView4.setText(ag6.M0(2131752142, null));
                                    } else {
                                        textView4.setText(ag6.M0(2131749191, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(ag6.M0(2131751094, null));
                            } else if (i == 2) {
                                textView4.setText(ag6.M0(2131752143, null));
                            } else {
                                textView4.setText(ag6.M0(2131749192, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(ag6.M0(2131751095, null));
                        } else if (i == 2) {
                            textView4.setText(ag6.M0(2131752144, null));
                        } else {
                            textView4.setText(ag6.M0(2131749193, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(ag6.M0(2131751096, null));
                    } else if (i == 2) {
                        textView4.setText(ag6.M0(2131752145, null));
                    } else {
                        textView4.setText(ag6.M0(2131749194, null));
                    }
                    if (ag6.a0) {
                        l.addView(textView4, j0f.o(-2, -2));
                        if (i == 0) {
                            l.addView(imageView, j0f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            l.addView(imageView, j0f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            l.addView(imageView, j0f.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            l.addView(imageView, j0f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            l.addView(imageView, j0f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            l.addView(imageView, j0f.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        l.addView(textView4, j0f.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749183;
        }
        tg4.v(15.0f, i2, 1, textView3, null);
        jwb.X(textView3, lvb.Zc, hvbVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(pl.M(260.0f));
        addView(textView3, j0f.t(-2, -2, (i == 2 ? ag6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
        i3 = 0;
        while (i3 < 4) {
        }
    }

    public void setStatusText(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.c;
            if (i3 >= arrayList.size()) {
                break;
            }
            ((TextView) arrayList.get(i3)).setTextColor(i);
            i3++;
        }
        while (true) {
            ArrayList arrayList2 = this.d;
            if (i2 >= arrayList2.size()) {
                return;
            }
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.Zc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
