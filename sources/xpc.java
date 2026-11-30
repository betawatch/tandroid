// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xpc extends FrameLayout {
    public final bmc a;
    public wpc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public xpc(Activity activity, bmc bmcVar) {
        super(activity);
        this.a = bmcVar;
        setWillNotDraw(true);
        wpc wpcVar = new wpc(activity, bmcVar);
        this.b = wpcVar;
        addView(wpcVar, que.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, que.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, que.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new j49(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new j49(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        wpc wpcVar = new wpc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            j49 j49Var = new j49(i, i2, i2, true, null);
            wpcVar.c = j49Var;
            j49Var.M(wpcVar);
        } else {
            wpcVar.a = new j49(i, i2, i2, true, null);
            j49 j49Var2 = new j49(i, i2, i2, true, null);
            wpcVar.b = j49Var2;
            j49Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        wpcVar.a(i3, z, false);
        wpcVar.setAlpha(0.0f);
        wpcVar.setOnBtnClickedListener(this.b.y);
        addView(wpcVar, que.a(53.5f, 53.5f, 1));
        wpc wpcVar2 = this.b;
        this.b = wpcVar;
        wpcVar.animate().alpha(1.0f).setDuration(250L).start();
        wpcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new xf8((Object) this, (Object) wpcVar2, (byte) 24)).start();
    }

    public final void c(int i) {
        this.b.a = new j49(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new j49(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = gl.M(53.5f);
        int F = km8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new j49(R.raw.camera_flip2, M, M, true, null);
                    wpc wpcVar = this.b;
                    wpcVar.c.M(wpcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        wpc wpcVar2 = this.b;
                        z3 = z == wpcVar2.w;
                        j49 j49Var = z ? wpcVar2.b : wpcVar2.a;
                        j49Var.M(wpcVar2);
                        j49Var.u0 = new spc(this, M, (byte) 1);
                        j49Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        wpc wpcVar3 = this.b;
                        z3 = z == wpcVar3.w;
                        j49 j49Var2 = z ? wpcVar3.b : wpcVar3.a;
                        j49Var2.M(wpcVar3);
                        j49Var2.u0 = new spc(this, M, (byte) 0);
                        j49Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new j49(R.raw.video_stop, M, M, true, null);
                this.b.b = new j49(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                wpc wpcVar4 = this.b;
                wpcVar4.b.M(wpcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = km8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : sc6.M0(2131742883, null) : sc6.M0(2131743147, null) : z ? sc6.M0(2131742882, null) : sc6.M0(2131742881, null) : sc6.M0(2131743050, null) : z ? sc6.M0(2131742874, null) : sc6.M0(2131742937, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-gl.M(4.0f)).setDuration(140L).setListener(new xf8(this, M0, (byte) 23)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(gl.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new epb(this, (byte) 23)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new j49(R.raw.call_mute, M, M, true, null);
            this.b.b = new j49(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            wpc wpcVar5 = this.b;
            wpcVar5.b.M(wpcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = km8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-gl.M(4.0f)).setDuration(140L).setListener(new xf8(this, M0, (byte) 23)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(gl.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new epb(this, (byte) 23)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(vpc vpcVar) {
        this.b.setOnBtnClickedListener(vpcVar);
    }
}
