// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class zw9 implements dy9 {
    public final /* synthetic */ cx9 a;

    public zw9(cx9 cx9Var) {
        this.a = cx9Var;
    }

    @Override // dy9
    public final void onRejoinRequested() {
        pl.e3(new l79(this, (byte) 29));
    }

    @Override // dy9
    public final void onStreamChannels(ArrayList arrayList) {
        pl.e3(new hi9(this, arrayList, (byte) 25));
    }
}
