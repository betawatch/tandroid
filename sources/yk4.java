// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yk4 extends fse {
    public final /* synthetic */ dl4 a;

    public yk4(dl4 dl4Var) {
        this.a = dl4Var;
    }

    @Override // fse
    public final boolean b(int i, int i2) {
        dl4 dl4Var = this.a;
        bl4 bl4Var = (bl4) dl4Var.h3.get(i);
        bl4 bl4Var2 = (bl4) dl4Var.g3.get(i2);
        if (!bl4Var.b(bl4Var2)) {
            return false;
        }
        byte b = bl4Var.d;
        if (b != 4) {
            return b == 6 ? bl4Var.c.equals(bl4Var2.c) : b == 7;
        }
        TLObject tLObject = bl4Var.f;
        if (tLObject instanceof TLRPC.User) {
            TLObject tLObject2 = bl4Var2.f;
            if (tLObject2 instanceof TLRPC.User) {
                return ((TLRPC.User) tLObject).id == ((TLRPC.User) tLObject2).id;
            }
        }
        if (!(tLObject instanceof TLRPC.Chat)) {
            return false;
        }
        TLObject tLObject3 = bl4Var2.f;
        return (tLObject3 instanceof TLRPC.Chat) && ((TLRPC.Chat) tLObject).id == ((TLRPC.Chat) tLObject3).id;
    }

    @Override // fse
    public final int c() {
        return this.a.g3.size();
    }

    @Override // fse
    public final int d() {
        return this.a.h3.size();
    }
}
