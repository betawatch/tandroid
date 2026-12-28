// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s81 b;
    public final /* synthetic */ p c;
    public final /* synthetic */ h81 d;

    public /* synthetic */ z71(s81 s81Var, p pVar, h81 h81Var, byte b) {
        this.a = b;
        this.b = s81Var;
        this.c = pVar;
        this.d = h81Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                Utilities.e.b(new z71(this.b, this.c, this.d, (byte) 1));
                break;
            default:
                this.b.o0(this.c, this.d);
                break;
        }
    }
}
