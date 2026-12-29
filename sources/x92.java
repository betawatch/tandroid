// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x92 extends LinearLayout {
    public final ule a;
    public final TextView b;
    public final ArrayList c;
    public final ArrayList d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x92(Activity activity, View view, int i, ule uleVar) {
        super(activity);
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.a = uleVar;
        setBackground(yle.f0(nm.M(18.0f), this, view, uleVar));
        setPadding(nm.M(16.0f), nm.M(12.0f), nm.M(16.0f), nm.M(12.0f));
        setOrientation(1);
        if (i == 0) {
            TextView textView = new TextView(activity);
            this.b = textView;
            textView.setTextSize(1, 15.0f);
            ane.X(textView, yle.Tc, uleVar);
            textView.setGravity(1);
            textView.setMaxWidth(nm.M(210.0f));
            arrayList.add(textView);
            addView(textView, euh.r(-2, -2, 49));
        } else if (i == 1) {
            TextView textView2 = new TextView(activity);
            this.b = textView2;
            textView2.setTextSize(1, 15.0f);
            ane.X(textView2, yle.Tc, uleVar);
            textView2.setGravity(1);
            textView2.setMaxWidth(nm.M(210.0f));
            arrayList.add(textView2);
            addView(textView2, euh.r(-2, -2, 49));
        } else {
            lc9 lc9Var = new lc9(activity);
            lc9Var.setAutoRepeat(true);
            lc9Var.f(R.raw.utyan_saved_messages, ex7.E1, ex7.E1, null);
            lc9Var.d();
            addView(lc9Var, euh.t(-2, -2, 49, 0, 2, 0, 0));
        }
        TextView textView3 = new TextView(activity);
        if (i == 0) {
            i2 = 2131751058;
        } else {
            if (i != 1) {
                textView3.setText(fj6.M0(2131752106, null));
                textView3.setTextSize(1, 16.0f);
                textView3.setTypeface(nm.o());
                textView3.setGravity(1);
                ane.X(textView3, yle.Tc, uleVar);
                arrayList.add(textView3);
                float f = 260.0f;
                textView3.setMaxWidth(nm.M(260.0f));
                addView(textView3, euh.t(-2, -2, (i == 2 ? fj6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
                i3 = 0;
                while (i3 < 4) {
                    LinearLayout m = sh4.m(activity, 0);
                    addView(m, euh.t(-2, -2, fj6.a0 ? 5 : 3, 0, 8, 0, 0));
                    ImageView imageView = new ImageView(activity);
                    float f2 = f;
                    int i4 = yle.Tc;
                    ane.s(imageView, i4, uleVar, PorterDuff.Mode.MULTIPLY);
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
                    ane.X(textView4, i4, uleVar);
                    this.c.add(textView4);
                    textView4.setGravity((fj6.a0 ? 5 : 3) | 16);
                    textView4.setMaxWidth(nm.M(f2));
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    if (i == 0) {
                                        textView4.setText(fj6.M0(2131751059, null));
                                    } else if (i == 2) {
                                        textView4.setText(fj6.M0(2131752108, null));
                                    } else {
                                        textView4.setText(fj6.M0(2131749087, null));
                                    }
                                }
                            } else if (i == 0) {
                                textView4.setText(fj6.M0(2131751060, null));
                            } else if (i == 2) {
                                textView4.setText(fj6.M0(2131752109, null));
                            } else {
                                textView4.setText(fj6.M0(2131749088, null));
                            }
                        } else if (i == 0) {
                            textView4.setText(fj6.M0(2131751061, null));
                        } else if (i == 2) {
                            textView4.setText(fj6.M0(2131752110, null));
                        } else {
                            textView4.setText(fj6.M0(2131749089, null));
                        }
                    } else if (i == 0) {
                        textView4.setText(fj6.M0(2131751062, null));
                    } else if (i == 2) {
                        textView4.setText(fj6.M0(2131752111, null));
                    } else {
                        textView4.setText(fj6.M0(2131749090, null));
                    }
                    if (fj6.a0) {
                        m.addView(textView4, euh.o(-2, -2));
                        if (i == 0) {
                            m.addView(imageView, euh.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, euh.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, euh.k(8.0f, 3.0f, 0.0f, 0.0f, -2, -2));
                        }
                    } else {
                        if (i == 0) {
                            m.addView(imageView, euh.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        } else if (i == 2) {
                            m.addView(imageView, euh.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                        } else {
                            m.addView(imageView, euh.k(0.0f, 4.0f, 8.0f, 0.0f, -2, -2));
                        }
                        m.addView(textView4, euh.o(-2, -2));
                    }
                    i3++;
                    f = f2;
                }
            }
            i2 = 2131749079;
        }
        sh4.u(15.0f, i2, 1, textView3, null);
        ane.X(textView3, yle.Tc, uleVar);
        arrayList.add(textView3);
        float f3 = 260.0f;
        textView3.setMaxWidth(nm.M(260.0f));
        addView(textView3, euh.t(-2, -2, (i == 2 ? fj6.a0 ? 5 : 3 : 1) | 48, 0, 8, 0, i == 2 ? 0 : 8));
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
            ((ImageView) arrayList2.get(i2)).setColorFilter(new PorterDuffColorFilter(yle.u0(yle.Tc, this.a), PorterDuff.Mode.MULTIPLY));
            i2++;
        }
    }
}
