// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z7c extends c8c {
    public final /* synthetic */ byte a;

    public /* synthetic */ z7c(byte b) {
        this.a = b;
    }

    @Override // c8c, org.telegram.tgnet.TLObject
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        switch (this.a) {
            case 0:
                mxb mxbVar = new mxb();
                this.type = mxbVar;
                int readInt32 = inputSerializedData.readInt32(z) & (-1025);
                this.flags = readInt32;
                mxbVar.request_write_access = TLObject.hasFlag(readInt32, 1);
                this.text = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    mxbVar.fwd_text = inputSerializedData.readString(z);
                }
                mxbVar.url = inputSerializedData.readString(z);
                mxbVar.bot = g6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.flags &= -4;
                break;
            case 1:
                mxb mxbVar2 = new mxb();
                this.type = mxbVar2;
                int readInt322 = inputSerializedData.readInt32(z);
                this.flags = readInt322;
                mxbVar2.request_write_access = TLObject.hasFlag(readInt322, 1);
                if (TLObject.hasFlag(this.flags, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 2)) {
                    mxbVar2.fwd_text = inputSerializedData.readString(z);
                }
                mxbVar2.url = inputSerializedData.readString(z);
                mxbVar2.bot = g6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                this.flags &= -4;
                break;
            case 2:
                nxb nxbVar = new nxb();
                this.type = nxbVar;
                int readInt323 = inputSerializedData.readInt32(z);
                this.flags = readInt323;
                if (TLObject.hasFlag(readInt323, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                nxbVar.user_id = g6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            case 3:
                this.type = new cxb();
                int readInt324 = inputSerializedData.readInt32(z);
                this.flags = readInt324;
                if (TLObject.hasFlag(readInt324, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                break;
            case 4:
                dxb dxbVar = new dxb();
                this.type = dxbVar;
                int readInt325 = inputSerializedData.readInt32(z) & (-1025);
                this.flags = readInt325;
                dxbVar.requires_password = TLObject.hasFlag(readInt325, 1);
                this.text = inputSerializedData.readString(z);
                dxbVar.data = inputSerializedData.readByteArray(z);
                this.flags &= -2;
                break;
            case 5:
                dxb dxbVar2 = new dxb();
                this.type = dxbVar2;
                int readInt326 = inputSerializedData.readInt32(z);
                this.flags = readInt326;
                dxbVar2.requires_password = TLObject.hasFlag(readInt326, 1);
                if (TLObject.hasFlag(this.flags, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                dxbVar2.data = inputSerializedData.readByteArray(z);
                this.flags &= -2;
                break;
            case 6:
                exb exbVar = new exb();
                this.type = exbVar;
                int readInt327 = inputSerializedData.readInt32(z);
                this.flags = readInt327;
                if (TLObject.hasFlag(readInt327, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                exbVar.copy_text = inputSerializedData.readString(z);
                break;
            case 7:
                this.type = new gxb();
                int readInt328 = inputSerializedData.readInt32(z);
                this.flags = readInt328;
                if (TLObject.hasFlag(readInt328, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                break;
            case 8:
                hxb hxbVar = new hxb();
                this.type = hxbVar;
                int readInt329 = inputSerializedData.readInt32(z) & (-1025);
                this.flags = readInt329;
                hxbVar.same_peer = TLObject.hasFlag(readInt329, 1);
                this.text = inputSerializedData.readString(z);
                hxbVar.query = inputSerializedData.readString(z);
                this.flags &= -2;
                break;
            case 9:
                jxb jxbVar = new jxb();
                this.type = jxbVar;
                this.flags = inputSerializedData.readInt32(z) & (-1025);
                this.text = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    jxbVar.fwd_text = inputSerializedData.readString(z);
                }
                jxbVar.url = inputSerializedData.readString(z);
                jxbVar.button_id = inputSerializedData.readInt32(z);
                this.flags &= -2;
                break;
            case 10:
                jxb jxbVar2 = new jxb();
                this.type = jxbVar2;
                int readInt3210 = inputSerializedData.readInt32(z);
                this.flags = readInt3210;
                if (TLObject.hasFlag(readInt3210, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                if (TLObject.hasFlag(this.flags, 1)) {
                    jxbVar2.fwd_text = inputSerializedData.readString(z);
                }
                jxbVar2.url = inputSerializedData.readString(z);
                jxbVar2.button_id = inputSerializedData.readInt32(z);
                this.flags &= -2;
                break;
            case 11:
                ixb ixbVar = new ixb();
                this.type = ixbVar;
                int readInt3211 = inputSerializedData.readInt32(z);
                this.flags = readInt3211;
                if (TLObject.hasFlag(readInt3211, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                ixbVar.url = inputSerializedData.readString(z);
                break;
            case 12:
                kxb kxbVar = new kxb();
                this.type = kxbVar;
                int readInt3212 = inputSerializedData.readInt32(z);
                this.flags = readInt3212;
                if (TLObject.hasFlag(readInt3212, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                kxbVar.user_id = inputSerializedData.readInt64(z);
                break;
            case 13:
                lxb lxbVar = new lxb();
                this.type = lxbVar;
                int readInt3213 = inputSerializedData.readInt32(z);
                this.flags = readInt3213;
                if (TLObject.hasFlag(readInt3213, 1024)) {
                    this.style = s7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                }
                this.text = inputSerializedData.readString(z);
                lxbVar.url = inputSerializedData.readString(z);
                break;
            case 14:
                nxb nxbVar2 = new nxb();
                this.type = nxbVar2;
                this.text = inputSerializedData.readString(z);
                nxbVar2.user_id = g6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
                break;
            case 15:
                this.type = new cxb();
                this.text = inputSerializedData.readString(z);
                break;
            case 16:
                dxb dxbVar3 = new dxb();
                this.type = dxbVar3;
                this.text = inputSerializedData.readString(z);
                dxbVar3.data = inputSerializedData.readByteArray(z);
                break;
            case 17:
                exb exbVar2 = new exb();
                this.type = exbVar2;
                this.text = inputSerializedData.readString(z);
                exbVar2.copy_text = inputSerializedData.readString(z);
                break;
            case 18:
                this.type = new gxb();
                this.text = inputSerializedData.readString(z);
                break;
            case 19:
                ixb ixbVar2 = new ixb();
                this.type = ixbVar2;
                this.text = inputSerializedData.readString(z);
                ixbVar2.url = inputSerializedData.readString(z);
                break;
            case 20:
                kxb kxbVar2 = new kxb();
                this.type = kxbVar2;
                this.text = inputSerializedData.readString(z);
                kxbVar2.user_id = inputSerializedData.readInt64(z);
                break;
            default:
                lxb lxbVar2 = new lxb();
                this.type = lxbVar2;
                this.text = inputSerializedData.readString(z);
                lxbVar2.url = inputSerializedData.readString(z);
                break;
        }
    }
}
