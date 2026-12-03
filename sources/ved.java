// default package

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import j$.util.Objects;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ved implements rb8 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ qib b;

    public ved(qib qibVar, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        Objects.requireNonNull(qibVar);
        this.b = qibVar;
    }

    @Override // rb8
    public final void a(Status status) {
        ((Map) this.b.b).remove(this.a);
    }
}
