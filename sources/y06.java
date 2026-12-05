// default package

import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class y06 implements gx7 {
    public final /* synthetic */ byte a;

    @Override // p54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new s54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                hx7 hx7Var = (hx7) obj2;
                hx7Var.a(h39.f, entry.getKey());
                hx7Var.a(h39.g, entry.getValue());
                return;
            default:
                throw new s54("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
