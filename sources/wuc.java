// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wuc extends FrameLayout {
    public final brc a;
    public vuc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public wuc(Activity activity, brc brcVar) {
        super(activity);
        this.a = brcVar;
        setWillNotDraw(true);
        vuc vucVar = new vuc(activity, brcVar);
        this.b = vucVar;
        addView(vucVar, j0f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, j0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, j0f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new u89(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new u89(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        vuc vucVar = new vuc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            u89 u89Var = new u89(i, i2, i2, true, null);
            vucVar.c = u89Var;
            u89Var.N(vucVar);
        } else {
            vucVar.a = new u89(i, i2, i2, true, null);
            u89 u89Var2 = new u89(i, i2, i2, true, null);
            vucVar.b = u89Var2;
            u89Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        vucVar.a(i3, z, false);
        vucVar.setAlpha(0.0f);
        vucVar.setOnBtnClickedListener(this.b.y);
        addView(vucVar, j0f.a(53.5f, 53.5f, 1));
        vuc vucVar2 = this.b;
        this.b = vucVar;
        vucVar.animate().alpha(1.0f).setDuration(250L).start();
        vucVar2.animate().alpha(0.0f).setDuration(250L).setListener(new ik8((Object) this, (Object) vucVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new u89(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new u89(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, boolean z, boolean z2) {
        boolean z3;
        String M0;
        TextView textView;
        int visibility;
        TextView textView2;
        if (this.c == i && z == this.b.w) {
            if (getVisibility() != 0) {
                setVisibility(0);
                return;
            }
            return;
        }
        if (getVisibility() != 0) {
            setVisibility(0);
        }
        int M = pl.M(53.5f);
        int F = xq8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new u89(R.raw.camera_flip2, M, M, true, null);
                    vuc vucVar = this.b;
                    vucVar.c.N(vucVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        vuc vucVar2 = this.b;
                        z3 = z == vucVar2.w;
                        u89 u89Var = z ? vucVar2.b : vucVar2.a;
                        u89Var.N(vucVar2);
                        u89Var.u0 = new ruc(this, M, (byte) 1);
                        u89Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        vuc vucVar3 = this.b;
                        z3 = z == vucVar3.w;
                        u89 u89Var2 = z ? vucVar3.b : vucVar3.a;
                        u89Var2.N(vucVar3);
                        u89Var2.u0 = new ruc(this, M, (byte) 0);
                        u89Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new u89(R.raw.video_stop, M, M, true, null);
                this.b.b = new u89(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                vuc vucVar4 = this.b;
                vucVar4.b.N(vucVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = xq8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : ag6.M0(2131742832, null) : ag6.M0(2131743096, null) : z ? ag6.M0(2131742831, null) : ag6.M0(2131742830, null) : ag6.M0(2131742999, null) : z ? ag6.M0(2131742823, null) : ag6.M0(2131742886, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-pl.M(4.0f)).setDuration(140L).setListener(new ik8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(pl.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new kcb(this, (byte) 29)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new u89(R.raw.call_mute, M, M, true, null);
            this.b.b = new u89(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            vuc vucVar5 = this.b;
            vucVar5.b.N(vucVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = xq8.F(i);
        if (F22 == 0) {
        }
        setContentDescription(M0);
        textView = this.d;
        visibility = textView.getVisibility();
        textView2 = this.e;
        if (visibility != 8) {
        }
        if (textView2.getText().equals(M0)) {
        }
        textView.animate().alpha(0.0f).translationY(-pl.M(4.0f)).setDuration(140L).setListener(new ik8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(pl.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new kcb(this, (byte) 29)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(uuc uucVar) {
        this.b.setOnBtnClickedListener(uucVar);
    }
}
