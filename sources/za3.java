// default package

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class za3 {
    public final Context a;
    public Boolean b;

    public za3(Context context) {
        this.a = context == null ? null : context.getApplicationContext();
    }

    public final h20 a(i10 i10Var, qq4 qq4Var) {
        Boolean bool;
        boolean booleanValue;
        qq4Var.getClass();
        int i = qq4Var.P;
        i10Var.getClass();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29 || i == -1) {
            return h20.d;
        }
        Boolean bool2 = this.b;
        if (bool2 != null) {
            booleanValue = bool2.booleanValue();
        } else {
            Context context = this.a;
            if (context != null) {
                String parameters = f20.e(context).getParameters("offloadVariableRateSupported");
                bool = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
                this.b = bool;
            } else {
                bool = Boolean.FALSE;
                this.b = bool;
            }
            booleanValue = bool.booleanValue();
        }
        String str = qq4Var.t;
        str.getClass();
        int c = rj7.c(str, qq4Var.l);
        if (c == 0 || i2 < pjf.u(c)) {
            return h20.d;
        }
        int i3 = qq4Var.O;
        if (i3 == -1) {
            i3 = pjf.v(qq4Var.N);
        }
        if (i3 == 0) {
            return h20.d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i).setChannelMask(i3).setEncoding(c).build();
            if (i2 >= 33) {
                int directPlaybackSupport = AudioManager.getDirectPlaybackSupport(build, i10Var.b());
                if ((directPlaybackSupport & 1) == 0) {
                    return h20.d;
                }
                r4 = (directPlaybackSupport & 3) == 3;
                g20 g20Var = new g20();
                g20Var.a = true;
                g20Var.b = r4;
                g20Var.c = booleanValue;
                return g20Var.a();
            }
            if (i2 < 31) {
                if (!AudioManager.isOffloadedPlaybackSupported(build, i10Var.b())) {
                    return h20.d;
                }
                g20 g20Var2 = new g20();
                g20Var2.a = true;
                g20Var2.c = booleanValue;
                return g20Var2.a();
            }
            int playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, i10Var.b());
            if (playbackOffloadSupport == 0) {
                return h20.d;
            }
            g20 g20Var3 = new g20();
            if (i2 > 32 && playbackOffloadSupport == 2) {
                r4 = true;
            }
            g20Var3.a = true;
            g20Var3.b = r4;
            g20Var3.c = booleanValue;
            return g20Var3.a();
        } catch (IllegalArgumentException unused) {
            return h20.d;
        }
    }
}
