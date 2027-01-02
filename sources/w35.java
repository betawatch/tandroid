// default package

import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w35 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ey9 b;

    public /* synthetic */ w35(ey9 ey9Var, byte b) {
        this.a = b;
        this.b = ey9Var;
    }

    public final Boolean a(MotionEvent motionEvent) {
        byte b = this.a;
        ey9 ey9Var = this.b;
        switch (b) {
            case 0:
                return ey9Var.c(motionEvent);
            default:
                return ey9Var.d(motionEvent);
        }
    }
}
