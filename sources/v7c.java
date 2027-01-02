// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class v7c extends TLObject implements TL_keyboard.KeyboardButtonProto {
    public s7c style;
    public String text;
    public bxb type;

    public static v7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        c8c c8cVar;
        c8c b = b(i);
        if (b == null) {
            u7c b2 = q7c.b(i);
            if (b2 == null) {
                c8cVar = null;
            } else {
                b2.readParams(inputSerializedData, z);
                c8c c8cVar2 = new c8c();
                c8cVar2.text = b2.text;
                c8cVar2.type = new fxb();
                c8cVar = c8cVar2;
            }
            if (c8cVar != null) {
                return c8cVar;
            }
        }
        return (v7c) TLObject.TLdeserialize("KeyboardInlineButton", b, inputSerializedData, i, z);
    }

    public static c8c b(int i) {
        switch (i) {
            case -1983540999:
                return new z7c((byte) 7);
            case -1816527947:
                return new a8c();
            case -1726768644:
                return new b8c();
            case -1344716869:
                return new z7c((byte) 15);
            case -1127960816:
                return new z7c((byte) 6);
            case -1057137399:
                return new z7c((byte) 12);
            case -802258988:
                return new z7c((byte) 0);
            case -670292500:
                return new z7c((byte) 11);
            case -433338016:
                return new z7c((byte) 5);
            case -398020192:
                return new z7c((byte) 13);
            case -376962181:
                return new z7c((byte) 14);
            case -183499015:
                return new z7c((byte) 10);
            case 90744648:
                return new z7c((byte) 8);
            case 280464681:
                return new z7c((byte) 9);
            case 297902882:
                return new c8c();
            case 326529584:
                return new z7c((byte) 21);
            case 629866245:
                return new z7c((byte) 19);
            case 814112961:
                return new z7c((byte) 20);
            case 901503851:
                return new z7c((byte) 4);
            case 1067792645:
                return new z7c((byte) 3);
            case 1358175439:
                return new z7c((byte) 18);
            case 1744911986:
                return new z7c((byte) 1);
            case 1748655686:
                return new z7c((byte) 16);
            case 1976723854:
                return new z7c((byte) 17);
            case 2103314375:
                return new z7c((byte) 2);
            default:
                return null;
        }
    }
}
