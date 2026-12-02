// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class wu9 implements gw9 {
    public final /* synthetic */ xu9 a;

    public wu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override // gw9
    public final void onRejoinRequested() {
        gl.d3(new v89(this, (byte) 24));
    }

    @Override // gw9
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ko9(this, arrayList, (byte) 13));
    }
}
