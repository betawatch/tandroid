// default package

import android.media.MediaRoute2Info;
import android.os.Bundle;
import java.util.List;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class wr6 implements kv4, bz6, t07, xt2, r07 {
    public final /* synthetic */ byte a;

    public /* synthetic */ wr6(boolean z, uba ubaVar, Bundle bundle) {
        this.a = (byte) 11;
    }

    public static /* bridge */ /* synthetic */ MediaRoute2Info c(Object obj) {
        return (MediaRoute2Info) obj;
    }

    @Override // bz6
    public final void a(ay6 ay6Var, int i) {
        switch (this.a) {
            case 4:
                ay6Var.getClass();
                break;
            case 5:
                ay6Var.b(i);
                break;
            default:
                ay6Var.getClass();
                break;
        }
    }

    @Override // xt2
    public final void accept(Object obj) {
        qi8 qi8Var = (qi8) obj;
        switch (this.a) {
            case 9:
                qi8Var.C0();
                break;
            case 10:
                qi8Var.d0();
                break;
            case 11:
            case 14:
            case 15:
            case 17:
            case 18:
            case 19:
            case 21:
            case 24:
            case 26:
            default:
                qi8Var.S();
                break;
            case 12:
                qi8Var.E0();
                break;
            case 13:
                qi8Var.C();
                break;
            case 16:
                qi8Var.I();
                break;
            case 20:
                qi8Var.a0();
                break;
            case 22:
                qi8Var.E();
                break;
            case 23:
                qi8Var.a();
                break;
            case 25:
                qi8Var.t();
                break;
            case 27:
                qi8Var.b();
                break;
            case 28:
                qi8Var.L0();
                break;
        }
    }

    @Override // r07
    public final void b(qi8 qi8Var, by6 by6Var, List list) {
        switch (this.a) {
            case 17:
                qi8Var.w0(list);
                break;
            default:
                qi8Var.w0(list);
                break;
        }
    }

    @Override // kv4
    public final Object j(Object obj) {
        switch (this.a) {
            case 0:
                return new TLRPC.TL_messageEntitySpoiler();
            default:
                return new TLRPC.TL_messageEntityStrike();
        }
    }

    @Override // t07
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        switch (this.a) {
            case 7:
                cz6Var.getClass();
                throw new ClassCastException();
            case 8:
                cz6Var.getClass();
                throw new ClassCastException();
            case 11:
                return cz6Var.m(by6Var);
            case 14:
                cz6Var.getClass();
                throw new ClassCastException();
            case 15:
                pmf pmfVar = cz6Var.e;
                cz6Var.q(by6Var);
                pmfVar.getClass();
                return cqe.c(new tca(-6));
            case 19:
                cz6Var.getClass();
                throw new ClassCastException();
            case 21:
                cz6Var.getClass();
                throw new ClassCastException();
            case 24:
                cz6Var.getClass();
                throw new ClassCastException();
            default:
                cz6Var.getClass();
                throw new ClassCastException();
        }
    }

    public /* synthetic */ wr6(byte b, Object obj, String str) {
        this.a = b;
    }

    public /* synthetic */ wr6(Object obj, byte b) {
        this.a = b;
    }

    public /* synthetic */ wr6(String str, int i, int i2, lu6 lu6Var, byte b) {
        this.a = b;
    }

    public /* synthetic */ wr6(byte b) {
        this.a = b;
    }
}
