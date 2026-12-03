// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public abstract class zi5 extends lfc {
    public final int Q;
    public final ArrayList R;
    public boolean S;
    public lbb T;
    public boolean U;
    public boolean V;
    public int W;
    public int X;
    public boolean Y;
    public int Z;
    public String a0;
    public String b0;
    public int c0;
    public fa5 d0;
    public final boolean[] e0;

    public zi5(mc9 mc9Var, Activity activity, int i) {
        super(mc9Var, activity, i, 0, false, null, null);
        this.R = new ArrayList();
        this.W = 0;
        this.X = -1;
        this.e0 = new boolean[1];
        this.w = new ax4((Object) this, (byte) 12);
        this.Q = i;
    }

    public static String Y(String str, boolean[] zArr) {
        if (zArr != null) {
            zArr[0] = false;
        }
        if (str == null || str.isEmpty()) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() <= 1) {
            return null;
        }
        if ((trim.charAt(0) != '#' && trim.charAt(0) != '$') || trim.indexOf(64) >= 0) {
            return null;
        }
        if (zArr != null) {
            zArr[0] = trim.charAt(0) == '$';
        }
        return trim.substring(1);
    }

    public final void W() {
        lbb lbbVar = this.T;
        if (lbbVar != null && lbbVar.I != 0) {
            ConnectionsManager.getInstance(lbbVar.c).cancelRequest(lbbVar.I, true);
            lbbVar.I = 0;
        }
        this.S = false;
        if (this.X >= 0) {
            ConnectionsManager.getInstance(this.Q).cancelRequest(this.X, true);
            this.X = -1;
        }
        pl.r(this.d0);
        this.W++;
        this.V = false;
    }

    public final void X() {
        mc9 mc9Var;
        if (TextUtils.isEmpty(this.a0) || this.Y || this.V || (mc9Var = this.d) == null) {
            return;
        }
        for (int i = 0; i < mc9Var.getChildCount(); i++) {
            if (mc9Var.getChildAt(i) instanceof mn4) {
                Z(this.a0);
                return;
            }
        }
    }

    public final void Z(String str) {
        this.a0 = str;
        String Y = Y(str, this.e0);
        if (!TextUtils.equals(this.b0, Y)) {
            this.R.clear();
            this.Y = false;
            this.Z = 0;
            W();
        } else if (this.V) {
            return;
        }
        int i = this.W + 1;
        this.W = i;
        if (Y == null) {
            return;
        }
        this.V = true;
        O(true);
        fa5 fa5Var = new fa5(this, i, Y, (byte) 2);
        this.d0 = fa5Var;
        pl.f3(fa5Var, 300L);
    }
}
