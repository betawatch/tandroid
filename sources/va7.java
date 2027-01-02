// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class va7 implements Consumer {
    public final /* synthetic */ rd7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ va7(rd7 rd7Var, long j) {
        this.a = rd7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        rd7 rd7Var = this.a;
        rd7Var.getClass();
        pm.h3(new m87(rd7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
