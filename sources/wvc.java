// default package

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wvc extends FrameLayout {
    public final bsc a;
    public vvc b;
    public int c;
    public final TextView d;
    public final TextView e;
    public int f;

    public wvc(Activity activity, bsc bscVar) {
        super(activity);
        this.a = bscVar;
        setWillNotDraw(true);
        vvc vvcVar = new vvc(activity, bscVar);
        this.b = vvcVar;
        addView(vvcVar, k1f.a(53.5f, 53.5f, 1));
        TextView textView = new TextView(activity);
        this.d = textView;
        textView.setGravity(1);
        textView.setTextSize(1, 11.0f);
        textView.setTextColor(-1);
        textView.setImportantForAccessibility(2);
        addView(textView, k1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        TextView textView2 = new TextView(activity);
        this.e = textView2;
        textView2.setGravity(1);
        textView2.setTextSize(1, 11.0f);
        textView2.setTextColor(-1);
        textView2.setImportantForAccessibility(2);
        addView(textView2, k1f.d(-1, -2.0f, 0, 0.0f, 58.0f, 0.0f, 2.0f));
        textView.setVisibility(8);
        textView2.setVisibility(8);
    }

    public final void a(int i) {
        this.b.a = new ia9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b = new ia9(R.raw.bt_to_speaker, i, i, true, null);
        this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
    }

    public final void b(int i, int i2, int i3, boolean z) {
        vvc vvcVar = new vvc(getContext(), this.a);
        if (i == R.raw.camera_flip2) {
            ia9 ia9Var = new ia9(i, i2, i2, true, null);
            vvcVar.c = ia9Var;
            ia9Var.N(vvcVar);
        } else {
            vvcVar.a = new ia9(i, i2, i2, true, null);
            ia9 ia9Var2 = new ia9(i, i2, i2, true, null);
            vvcVar.b = ia9Var2;
            ia9Var2.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
        }
        vvcVar.a(i3, z, false);
        vvcVar.setAlpha(0.0f);
        vvcVar.setOnBtnClickedListener(this.b.y);
        addView(vvcVar, k1f.a(53.5f, 53.5f, 1));
        vvc vvcVar2 = this.b;
        this.b = vvcVar;
        vvcVar.animate().alpha(1.0f).setDuration(250L).start();
        vvcVar2.animate().alpha(0.0f).setDuration(250L).setListener(new qj8((Object) this, (Object) vvcVar2, (byte) 25)).start();
    }

    public final void c(int i) {
        this.b.a = new ia9(R.raw.speaker_to_bt, i, i, true, null);
        this.b.b = new ia9(R.raw.speaker_to_bt, i, i, true, null);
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
        int M = bm.M(53.5f);
        int F = js8.F(i);
        if (F != 0) {
            if (F == 1) {
                int i2 = this.c;
                if (i2 == 5 || i2 == 4) {
                    b(R.raw.camera_flip2, M, i, z);
                    z3 = true;
                } else if (i2 != 2) {
                    this.b.c = new ia9(R.raw.camera_flip2, M, M, true, null);
                    vvc vvcVar = this.b;
                    vvcVar.c.N(vvcVar);
                }
            } else if (F != 2) {
                if (F == 3) {
                    int i3 = this.c;
                    if (i3 == 5) {
                        vvc vvcVar2 = this.b;
                        z3 = z == vvcVar2.w;
                        ia9 ia9Var = z ? vvcVar2.b : vvcVar2.a;
                        ia9Var.N(vvcVar2);
                        ia9Var.u0 = new rvc(this, M, (byte) 1);
                        ia9Var.start();
                    } else if (i3 == 2) {
                        b(R.raw.bt_to_speaker, M, i, z);
                        z3 = true;
                    } else if (i3 != 4) {
                        a(M);
                    }
                } else if (F == 4) {
                    int i4 = this.c;
                    if (i4 == 4) {
                        vvc vvcVar3 = this.b;
                        z3 = z == vvcVar3.w;
                        ia9 ia9Var2 = z ? vvcVar3.b : vvcVar3.a;
                        ia9Var2.N(vvcVar3);
                        ia9Var2.u0 = new rvc(this, M, (byte) 0);
                        ia9Var2.start();
                    } else if (i4 == 2) {
                        b(R.raw.speaker_to_bt, M, i, z);
                        z3 = true;
                    } else if (i4 != 5) {
                        c(M);
                    }
                }
            } else if (this.c != 3) {
                this.b.a = new ia9(R.raw.video_stop, M, M, true, null);
                this.b.b = new ia9(R.raw.video_stop, M, M, true, null);
                this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
                vvc vvcVar4 = this.b;
                vvcVar4.b.N(vvcVar4);
            }
            if (!z3) {
                this.b.a(i, z, (this.c == 0 || z2) ? false : true);
            }
            int F2 = js8.F(i);
            M0 = F2 == 0 ? F2 != 1 ? F2 != 2 ? F2 != 3 ? F2 != 4 ? "" : kh6.M0(2131742824, null) : kh6.M0(2131743088, null) : z ? kh6.M0(2131742823, null) : kh6.M0(2131742822, null) : kh6.M0(2131742991, null) : z ? kh6.M0(2131742815, null) : kh6.M0(2131742878, null);
            setContentDescription(M0);
            textView = this.d;
            visibility = textView.getVisibility();
            textView2 = this.e;
            if (visibility != 8 && textView2.getVisibility() == 8) {
                textView.setVisibility(0);
                textView.setText(M0);
                textView2.setText(M0);
            } else if (textView2.getText().equals(M0) || !textView.getText().equals(M0)) {
                textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new qj8(this, M0, (byte) 24)).start();
                textView2.setText(M0);
                textView2.setVisibility(0);
                textView2.setAlpha(0.0f);
                textView2.setTranslationY(bm.M(5.0f));
                textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new mvc(this, (byte) 1)).start();
            }
            this.c = i;
        }
        if (this.c != 1) {
            this.b.a = new ia9(R.raw.call_mute, M, M, true, null);
            this.b.b = new ia9(R.raw.call_mute, M, M, true, null);
            this.b.b.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.MULTIPLY));
            vvc vvcVar5 = this.b;
            vvcVar5.b.N(vvcVar5);
        }
        z3 = false;
        if (!z3) {
        }
        int F22 = js8.F(i);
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
        textView.animate().alpha(0.0f).translationY(-bm.M(4.0f)).setDuration(140L).setListener(new qj8(this, M0, (byte) 24)).start();
        textView2.setText(M0);
        textView2.setVisibility(0);
        textView2.setAlpha(0.0f);
        textView2.setTranslationY(bm.M(5.0f));
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(150L).setListener(new mvc(this, (byte) 1)).start();
        this.c = i;
    }

    public void setOnBtnClickedListener(uvc uvcVar) {
        this.b.setOnBtnClickedListener(uvcVar);
    }
}
